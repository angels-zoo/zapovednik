package ru.sangel.zaya.ui.main.map

import android.Manifest
import android.os.Bundle
import android.view.View
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import com.yandex.mapkit.Animation
import com.yandex.mapkit.MapKitFactory
import com.yandex.mapkit.layers.ObjectEvent
import com.yandex.mapkit.map.CameraPosition
import com.yandex.mapkit.map.CameraUpdateReason
import com.yandex.mapkit.map.IconStyle
import com.yandex.mapkit.map.RotationType
import com.yandex.mapkit.mapview.MapView
import com.yandex.mapkit.user_location.UserLocationView
import com.yandex.runtime.image.ImageProvider
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel
import ru.sangel.zaya.R
import ru.sangel.zaya.databinding.FragmentMapBinding
import ru.sangel.zaya.presentation.map.MapViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.repeatOnLifecycle

class MapFragment : Fragment(R.layout.fragment_map){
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
                viewModel.mapPoints.collect { points ->
                    val actions = points.map { point ->
                        if (! viewModel.mapPts.isPointExist(point.userId)) MapPointAction.ADD to point
                        else MapPointAction.UPDATE to point
                    }
                    actions.forEach{(action, point) ->
                        when (action){
                            MapPointAction.ADD -> {
                                viewModel.mapPts.addPoint(
                                    point.userId,
                                    map.mapObjects
                                        .addPlacemark()
                                        .setupNearUser(requireContext(), point.location, null, point.name),
                                )
                            }
                            MapPointAction.UPDATE -> {
                                viewModel.mapPts.updatePoint(point.userId, point.location)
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

    companion object {
        enum class MapPointAction {
            ADD,
            UPDATE
        }
    }
}

