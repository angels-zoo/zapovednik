package ru.sangel.zaya.presentation.components.main.device

import com.arkivanov.decompose.value.Value
import ru.sangel.zaya.presentation.entities.DeviceUiEntity
import ru.sangel.zaya.presentation.entities.SosState

interface DeviceComponent {
    val model: Value<Model>

    fun getUser()

    fun onDeviceClick(address: String)

    fun setBluetoothAvailability(boolean: Boolean)

    fun toAddDevice()

    fun createNewEvent(calledSecurityGroup: Boolean, calledUsers: Boolean)

    fun stopEvent()

    fun getEvent()

    data class Model(
        val name: String,
        val bluetoothAvailable: Boolean,
        val devices: List<DeviceUiEntity>,

        val sosState: SosState = SosState.Idle,
        val isEventCreated: Boolean = false,
    )
}
