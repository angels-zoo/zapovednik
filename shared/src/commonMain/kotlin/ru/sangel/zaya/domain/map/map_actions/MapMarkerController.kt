package ru.sangel.zaya.domain.map.map_actions

import kotlinx.coroutines.flow.Flow
import ru.sangel.zaya.domain.entity.MapMarker

interface MapMarkerController {
    val mapMarkers: Flow<List<MapMarker>>
}