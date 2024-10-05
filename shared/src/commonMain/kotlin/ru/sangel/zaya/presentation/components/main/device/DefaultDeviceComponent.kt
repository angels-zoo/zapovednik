package ru.sangel.zaya.presentation.components.main.device

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.arkivanov.decompose.value.update
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.koin.java.KoinJavaComponent.inject
import ru.sangel.zaya.data.device.DeviceRepository
import ru.sangel.zaya.data.users.UsersRepository
import ru.sangel.zaya.presentation.components.BaseComponent
import kotlin.coroutines.CoroutineContext

class DefaultDeviceComponent(
    private val componentContext: ComponentContext,
    private val deviceRepository: DeviceRepository,
    private val usersRepository: UsersRepository,
    private val toAddDevice: () -> Unit,
    coroutineContext: CoroutineContext = Dispatchers.IO,
) : DeviceComponent, BaseComponent(componentContext, coroutineContext), ComponentContext by componentContext {
    private val _model = MutableValue(DeviceComponent.Model("", true, emptyList()))

    //private val usersRepository: UsersRepository by inject(UsersRepository::class.java)

    override val model: Value<DeviceComponent.Model> = _model

    override fun onException(error: String?) {
        TODO("Not yet implemented")
    }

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
        coroutineScope.launchWithExceptionHandler    {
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
}
