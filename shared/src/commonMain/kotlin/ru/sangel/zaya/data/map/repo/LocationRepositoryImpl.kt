package ru.sangel.zaya.data.map.repo

import ru.sangel.zaya.data.map.entities.LocationEntity
import ru.sangel.zaya.data.map.source.LocationSource

class LocationRepositoryImpl(
    private val locationSource: LocationSource
) : LocationRepository {

    override suspend fun getLocationCoarse(): LocationEntity? {
        return locationSource.getLocationCoarse()
    }

    override suspend fun getLinkLocation(): String? {
        return locationSource.getLinkLocation()
    }
}