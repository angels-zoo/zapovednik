package ru.sangel.zaya.data.map.repo

import ru.sangel.zaya.data.map.entities.LocationEntity

interface LocationRepository {
    suspend fun getLocationCoarse(): LocationEntity?
    suspend fun getLinkLocation(): String?
}