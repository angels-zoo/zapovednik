package ru.sangel.zaya.data.map.source

import ru.sangel.zaya.data.map.entities.LocationEntity

class StubLocationSource : LocationSource {

    override suspend fun getLocationCoarse(): LocationEntity? {
        return LocationEntity(60.0, 60.0)
    }

    override suspend fun getLinkLocation(): String? {
        return ""
    }
}