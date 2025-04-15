package ru.sangel.zaya.presentation.components.main.device

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.arkivanov.decompose.value.update
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import ru.sangel.zaya.data.device.DeviceRepository
import ru.sangel.zaya.data.map.repo.LocationRepository
import ru.sangel.zaya.data.users.UsersRemoteRepository
import ru.sangel.zaya.presentation.components.BaseComponent
import ru.sangel.zaya.presentation.entities.SosState
import kotlin.coroutines.CoroutineContext

class DefaultDeviceComponent(
    private val componentContext: ComponentContext,
    private val deviceRepository: DeviceRepository,
    private val usersRepository: UsersRemoteRepository,
    private val locationRepository: LocationRepository,
    private val toAddDevice: () -> Unit,
    coroutineContext: CoroutineContext = Dispatchers.IO,
) : DeviceComponent, BaseComponent(componentContext, coroutineContext) {
    private val _model = MutableValue(DeviceComponent.Model("", true, emptyList()))

    override val model: Value<DeviceComponent.Model> = _model

    private var isCounting = false

    init {
        coroutineScope.launchWithExceptionHandler {
            getUser()
            deviceRepository.pairedDevices.collect { deviceUiEntities ->
                withContext(Dispatchers.Main) {
                    _model.update {
                        it.copy(devices = deviceUiEntities)
                    }
                }
            }
        }
    }

    override fun getUser() {
        coroutineScope.launchWithExceptionHandler {
            val user = usersRepository.getMine()
            withContext(Dispatchers.Main) {
                _model.update {
                    it.copy(name = user.email)
                }
            }
        }
    }

    override fun onDeviceClick(address: String) {
    }

    override fun setBluetoothAvailability(boolean: Boolean) {
        _model.update {
            it.copy(bluetoothAvailable = boolean)
        }
    }

    override fun toAddDevice() = toAddDevice.invoke()

    private fun startCountdown() {
        if (isCounting) return

        isCounting = true
        coroutineScope.launchWithExceptionHandler {
            while (isCounting) {
                delay(1000L)
                val updatedState = when (val currentSosState = _model.value.sosState) {
                    is SosState.FindSavers -> {
                        val newTime = currentSosState.countdownSec - 1
                        if (newTime <= 0) SosState.SaversFounded(200)
                        else SosState.FindSavers(newTime)
                    }
                    is SosState.SaversFounded -> {
                        val newTime = currentSosState.countdownSec - 1
                        if (newTime <= 0) SosState.Idle
                        else SosState.SaversFounded(newTime)
                    }
                    is SosState.CancelWait -> {
                        val newTime = currentSosState.countdownSec - 1
                        if (newTime <= 0) SosState.FindSavers(200)
                        else SosState.CancelWait(newTime)
                    }
                    else -> currentSosState
                }
                _model.update { it.copy(sosState = updatedState) }

                if (updatedState is SosState.Idle) {
                    isCounting = false
                }
            }
        }
    }

    override fun createNewEvent(calledSecurityGroup: Boolean, calledUsers: Boolean) {
        if (calledSecurityGroup){
            _model.update {
                it.copy(sosState = SosState.CancelWait(20), isEventCreated = true)
            }
        }
        coroutineScope.launchWithExceptionHandler {
            withContext(Dispatchers.Main) {
                val location = locationRepository.getLocationCoarse()
                location?.let {
                    val lat = it.latitude
                    val lon = it.longitude
                    deviceRepository.createNewEvent(lat, lon, calledSecurityGroup, calledUsers)
                    if (calledSecurityGroup) startCountdown()
                }
            }
        }
    }

    override fun stopEvent() {
        _model.update {
            it.copy(sosState = SosState.Idle, isEventCreated = false)
        }
        coroutineScope.launchWithExceptionHandler {
            deviceRepository.stopEvent()
            isCounting = false
        }
    }

    override fun getEvent() {
        coroutineScope.launchWithExceptionHandler {
            deviceRepository.getEvent()
        }
    }
}
