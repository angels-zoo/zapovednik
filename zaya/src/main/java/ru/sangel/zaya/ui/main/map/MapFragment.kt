package ru.sangel.zaya.ui.main.map

import android.Manifest
import android.os.Bundle
import android.view.View
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.lifecycle.viewModelScope
import com.yandex.mapkit.Animation
import com.yandex.mapkit.MapKitFactory
import com.yandex.mapkit.map.CameraPosition
import com.yandex.mapkit.map.CameraUpdateReason
import com.yandex.mapkit.mapview.MapView
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel
import ru.sangel.zaya.R
import ru.sangel.zaya.databinding.FragmentMapBinding
import ru.sangel.zaya.presentation.map.MapPointAction
import ru.sangel.zaya.presentation.map.MapViewModel


class MapFragment : Fragment(R.layout.fragment_map) {
    private var mapView: MapView? = null
    private val viewModel: MapViewModel by viewModel()
    private var binding: FragmentMapBinding? = null

    private val setupUserLocationLayer =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) {
            if (it) {
                setupUserLocationLayer()
                observeMapPoints()
            }
        }

    override fun onStart() {
        super.onStart()
        MapKitFactory.getInstance().onStart()
        mapView?.onStart()
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?,
    ) {
        super.onViewCreated(view, savedInstanceState)
        binding = FragmentMapBinding.bind(view)
        mapView = binding!!.root

        val currCameraPosition = viewModel.getCameraPosition()
        if (currCameraPosition != null) {
            mapView!!.mapWindow.map.move(currCameraPosition)
        }

        setupUserLocationLayer()
        observeMapZoom(mapView!!)
        observeMapCameraPosition(mapView!!)
        observeMapPoints()
    }

    override fun onDestroy() {
        super.onDestroy()
        viewModel.mapPts.deleteAllPoints()
    }

    override fun onStop() {
        val mapKit = MapKitFactory.getInstance()
        mapKit.onStop()
        mapView?.onStop()
        super.onStop()
    }

    private fun observeMapPoints() {
        val map = mapView!!.mapWindow.map
        viewModel.viewModelScope.launch {
            lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED){
                viewModel.mapPoints.collect { event ->
                    when (event) {
                        is MapPointAction.AddPoint -> {
                            if (!viewModel.mapPts.isPointExist(event.userId)) {
                                val mark = map.mapObjects
                                    .addPlacemark()
                                    .setupNearUser(requireContext(), event.location, null, event.name)
                                viewModel.mapPts.addPoint(
                                    event.userId,
                                    mark,
                                )
                                viewModel.onObjectAdded(mark, requireContext(), R.drawable.ic_map_user)

                            }
                        }
                        is MapPointAction.UpdatePoint -> {
                            val mark = viewModel.mapPts.getPoint(event.userId)
                            viewModel.mapPts.updatePoint(event.userId, event.location)
                            if (mark != null) {
                                mark.geometry = event.location
                                viewModel.onObjectUpdated(
                                    mark,
                                    requireContext(),
                                    R.drawable.ic_map_user
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    private fun observeMapCameraPosition(mapView: MapView) {
        mapView?.mapWindow?.map?.addCameraListener { _, cameraPosition, cameraUpdateReason, _ ->
            if (cameraUpdateReason == CameraUpdateReason.GESTURES) {
                viewModel.setZoom(cameraPosition.zoom)
            }
            viewModel.updateCamera(cameraPosition)
        }
    }

    private fun observeMapZoom(mapView: MapView) {
        viewModel.viewModelScope.launch {
            lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.zoom.collect {
                    mapView?.let { mapView ->
                        val cameraPosition = mapView.mapWindow.map.cameraPosition
                        val newCameraPosition =
                            CameraPosition(
                                cameraPosition.target,
                                it,
                                cameraPosition.azimuth,
                                cameraPosition.tilt,
                            )
                        mapView.mapWindow.map.move(
                            newCameraPosition,
                            Animation(Animation.Type.LINEAR, 1f),
                            null,
                        )
                    }
                }
            }
        }
    }

    private fun setupUserLocationLayer() {
        mapView?.let { mapView ->
            val locationPermission = viewModel.checkPermission(requireContext())
            if (!locationPermission) {
                setupUserLocationLayer.launch(Manifest.permission.ACCESS_FINE_LOCATION)
                return
            }
            val mapKit = MapKitFactory.getInstance()
            val userLocation = mapKit.createUserLocationLayer(mapView.mapWindow)
            userLocation.isVisible = true
        }
    }
}

