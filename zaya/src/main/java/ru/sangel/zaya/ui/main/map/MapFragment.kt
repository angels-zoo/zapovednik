package ru.sangel.zaya.ui.main.map

import android.Manifest
import android.os.Bundle
import android.view.View
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.repeatOnLifecycle
import androidx.lifecycle.viewModelScope
import com.yandex.mapkit.Animation
import com.yandex.mapkit.MapKitFactory
import com.yandex.mapkit.map.CameraListener
import com.yandex.mapkit.map.CameraUpdateReason
import com.yandex.mapkit.map.Map
import com.yandex.mapkit.map.MapObjectTapListener
import com.yandex.mapkit.map.MapWindow
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel
import ru.sangel.zaya.R
import ru.sangel.zaya.databinding.FragmentMapBinding
import ru.sangel.zaya.presentation.map.MapPointAction
import ru.sangel.zaya.presentation.map.MapViewModel


class MapFragment : Fragment(R.layout.fragment_map) {

    private lateinit var binding: FragmentMapBinding
    private lateinit var map: Map
    private lateinit var mapWindow: MapWindow

    private val viewModel: MapViewModel by viewModel()
    private var onPointerClickListener: MapObjectTapListener? = null
    private val setupUserLocationLayer =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) {
            if (it) {
                setupUserLocationLayer()
                observeMapPoints()
            }
        }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?,
    ) {
        super.onViewCreated(view, savedInstanceState)
        binding = FragmentMapBinding.bind(view)
        mapWindow = binding.root.mapWindow
        map = mapWindow.map

        val currCameraPosition = viewModel.getCameraPosition()
        if (currCameraPosition != null) {
            map.move(
                currCameraPosition,
                Animation(Animation.Type.SMOOTH, 1f),
                null
            )
        }

        setupUserLocationLayer()
        observeMapPoints()
    }

    override fun onStart() {
        super.onStart()
        MapKitFactory.getInstance().onStart()
        binding.root.onStart()

        observeProgrammaticCameraPosition()
        map.addCameraListener(cameraListener)
    }

    override fun onStop() {
        binding.root.onStop()
        MapKitFactory.getInstance().onStop()
        super.onStop()
    }

    override fun onDestroy() {
        super.onDestroy()
        viewModel.mMapPoints.deleteAllPoints()
    }

    fun setOnPointerClickListener(touchListener: MapObjectTapListener) {
        onPointerClickListener?.let { map.mapObjects.removeTapListener(it) }
        onPointerClickListener = touchListener
        map.mapObjects.addTapListener(touchListener)
    }

    private fun observeProgrammaticCameraPosition() {
        CoroutineScope(Dispatchers.Main).launch {
            viewModel.cameraPosition.filterNotNull().collect { cameraPosition ->
                map.move(
                    cameraPosition,
                    Animation(Animation.Type.SMOOTH, 1f),
                    null
                )
            }
        }
    }

    private val cameraListener = CameraListener { _, cameraPosition, cameraUpdateReason, _ ->
        if (cameraUpdateReason == CameraUpdateReason.GESTURES) {
            viewModel.updateCamera(cameraPosition)
        }
    }

    private fun setupUserLocationLayer() {
        val locationPermission = viewModel.checkPermission(requireContext())
        if (!locationPermission) {
            setupUserLocationLayer.launch(Manifest.permission.ACCESS_FINE_LOCATION)
            return
        }
        val mapKit = MapKitFactory.getInstance()
        val userLocation = mapKit.createUserLocationLayer(mapWindow)
        userLocation.isVisible = true
    }

    private fun observeMapPoints() {
        viewModel.viewModelScope.launch {
            lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED){
                viewModel.mapPoints.collect { event ->
                    when (event) {
                        is MapPointAction.AddPoint -> {
                            if (!viewModel.mMapPoints.isPointExist(event.userId)) {
                                val mark = map.mapObjects
                                    .addPlacemark()
                                    .setupNearUser(
                                        context = requireContext(),
                                        location = event.location,
                                        userId = event.userId,
                                        userImage = null,
                                        name = event.name
                                    )
                                viewModel.mMapPoints.addPoint(
                                    event.userId,
                                    mark,
                                )
                                viewModel.onObjectAdded(mark, requireContext(), R.drawable.ic_map_user)
                            }
                        }
                        is MapPointAction.UpdatePoint -> {
                            val mark = viewModel.mMapPoints.getPoint(event.userId)
                            viewModel.mMapPoints.updatePoint(event.userId, event.location)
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
}

