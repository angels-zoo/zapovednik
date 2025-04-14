package ru.sangel.zaya.presentation.components.main.map

interface MapComponent {

    fun cameraToUser()

    fun plusZoom()

    fun minusZoom()

    fun getUser(id: String)
}
