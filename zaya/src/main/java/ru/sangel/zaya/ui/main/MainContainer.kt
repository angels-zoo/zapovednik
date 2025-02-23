package ru.sangel.zaya.ui.main

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.times
import com.arkivanov.decompose.extensions.compose.stack.Children
import com.arkivanov.decompose.extensions.compose.stack.animation.fade
import com.arkivanov.decompose.extensions.compose.stack.animation.stackAnimation
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import ru.sangel.common.ui.theme.SangelTheme
import ru.sangel.zaya.R
import ru.sangel.zaya.ui.main.device.ConnectDeviceScreen
import ru.sangel.zaya.ui.main.device.DeviceScreen
import ru.sangel.zaya.ui.main.map.MapScreen
import ru.sangel.zaya.ui.settings.SettingsContainer
import ru.sangel.zaya.presentation.components.main.MainComponent
import kotlin.reflect.KClass

@Composable
fun MainContainer(component: MainComponent) {
    val childStack by component.stack.subscribeAsState()
    val activeComponent = childStack.active.instance
    Scaffold(
        bottomBar = {
            MainNavigationBar(activeComponent, component)
        },
        containerColor = MaterialTheme.colorScheme.surfaceContainer,
    ) { paddingValues ->
        Children(
            stack = component.stack,
            modifier = Modifier.padding(bottom = paddingValues.calculateBottomPadding()),
            animation = stackAnimation(fade()),
        ) {
            when (val config = it.instance) {
                is MainComponent.Child.Device -> DeviceScreen(config.component)
                is MainComponent.Child.Settings -> SettingsContainer(config.component)
                is MainComponent.Child.Map -> MapScreen(paddingValues, config.component)
                is MainComponent.Child.AddDevice -> ConnectDeviceScreen(paddingValues, config.compmonent)
            }
        }
    }
}

@Composable
private fun MainNavigationBar(
    activeComponent: MainComponent.Child,
    component: MainComponent,
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.background,
        modifier = Modifier
            .fillMaxWidth()
//            .wrapContentHeight()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
        ) {
            NavigationActiveSlider(
                activeChild = activeComponent,
                childrenInOrder = listOf(
                    MainComponent.Child.Map::class,
                    MainComponent.Child.Device::class,
                    MainComponent.Child.Settings::class
                )
            )
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier.fillMaxWidth()
            ) {
                NavigationItem(
                    painter = painterResource(id = R.drawable.ic_map),
                    activeChild = activeComponent,
                    targetChild = MainComponent.Child.Map::class,
                    onClick = component::toMap,
                )
                NavigationItem(
                    painter = painterResource(id = R.drawable.ic_device),
                    activeChild = activeComponent,
                    targetChild = MainComponent.Child.Device::class,
                    onClick = component::toDevice,
                )
                NavigationItem(
                    painter = painterResource(id = R.drawable.ic_settings),
                    activeChild = activeComponent,
                    targetChild = MainComponent.Child.Settings::class,
                    onClick = component::toSettings,
                )
            }
        }
    }
}

@Composable
private fun NavigationActiveSlider(
    childrenInOrder: List<KClass<out MainComponent.Child>>,
    activeChild: MainComponent.Child
) {
    val pos = childrenInOrder.indexOf(activeChild::class)

    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
        val sliderWidth = maxWidth / childrenInOrder.size
        val targetOffset = sliderWidth * pos

        val animatedOffset by animateDpAsState(
            targetValue = targetOffset,
            animationSpec = tween(
                durationMillis = 200,
                easing = FastOutSlowInEasing
            ), label = ""
        )
        Box(
            modifier = Modifier
                .offset {
                    IntOffset(
                        animatedOffset
                            .toPx()
                            .toInt(), 0
                    )
                }
                .width(sliderWidth)
                .height(4.dp)
                .padding(horizontal = sliderWidth / 4)
                .background(
                    color = SangelTheme.colors.majorGreen,
                    shape = RoundedCornerShape(percent = 50)
                )
        )
    }
}

@Composable
private fun <T : MainComponent.Child> RowScope.NavigationItem(
    painter: Painter,
    activeChild: MainComponent.Child,
    targetChild: KClass<T>,
    onClick: () -> Unit,
) {
    NavigationBarItem(
        selected = activeChild::class == targetChild,
        onClick = onClick,
        colors = NavigationBarItemDefaults.colors(
            selectedIconColor = MaterialTheme.colorScheme.primary,
            unselectedIconColor = MaterialTheme.colorScheme.onBackground,
            indicatorColor = Color.Transparent,
        ),
        modifier = Modifier.navigationBarsPadding(),
        icon = {
            Image(
                painter = painter,
                contentDescription = null,
                modifier = Modifier.size(32.dp),
                colorFilter = ColorFilter.tint(
                    if (activeChild::class == targetChild) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.onBackground
                    },
                ),
            )
        },
    )
}
