package ru.sangel.zaya.domain.map

import ru.sangel.zaya.domain.map.map_actions.MapActions
import ru.sangel.zaya.domain.map.map_actions.MapCameraController
import ru.sangel.zaya.domain.map.map_actions.MapMarkerController

class MapActionsImpl(
    camera: MapCameraController,
    marker: MapMarkerController
) : MapActions,
    MapCameraController by camera,
    MapMarkerController by marker