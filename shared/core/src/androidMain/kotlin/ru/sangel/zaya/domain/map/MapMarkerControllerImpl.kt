package ru.sangel.zaya.domain.map

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.cancel
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.isActive
import ru.sangel.zaya.BadRequestException
import ru.sangel.zaya.data.map.repo.LocationRepository
import ru.sangel.zaya.data.map.repo.MapRepository
import ru.sangel.zaya.domain.entity.MapMarker
import ru.sangel.zaya.domain.entity.MarkerType
import ru.sangel.zaya.domain.map.map_actions.MapMarkerController

class MapMarkerControllerImpl(
    private val mapRepository: MapRepository,
    private val locRepo: LocationRepository
) : MapMarkerController {

    override val mapMarkers: Flow<List<MapMarker>> = channelFlow {
        try {
            val myLocation = locRepo.getLocationCoarse() ?: return@channelFlow
            while (currentCoroutineContext().isActive) {
                val events = mapRepository.observeHelp(myLocation).eventsIds
                val eventsStatus = events.map { async { mapRepository.getEventStatus(it) } }.awaitAll()

                val mapMarkers = eventsStatus.mapIndexed { i, eventStatus ->
                    MapMarker(
                        latitude = eventStatus.latitude.toDouble(),
                        longitude = eventStatus.longitude.toDouble(),
                        type = MarkerType.Event(events[i])
                    )
                }
                send(mapMarkers)
                delay(3_000)
            }
        } catch (e: BadRequestException) {
            // Вызывается при observeHelp когда у нас имеется активное событие
            cancel()
        } catch (e: CancellationException) {
            // При отмене корутины приложение не должно падать
        }
    }

}