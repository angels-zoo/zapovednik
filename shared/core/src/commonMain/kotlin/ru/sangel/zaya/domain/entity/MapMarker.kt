package ru.sangel.zaya.domain.entity

data class MapMarker(
    val latitude: Double,
    val longitude: Double,
    val type: MarkerType
)

sealed class MarkerType {
    object EmptyMarker: MarkerType()
    data class Event(val eventId: String): MarkerType()
}