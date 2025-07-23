package ru.sangel.zaya.data.map.source

import ru.sangel.zaya.data.map.entities.LocationEntity

interface LocationSource {
    suspend fun getLocationCoarse(): LocationEntity?
    suspend fun getLinkLocation(): String?
}