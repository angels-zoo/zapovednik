package ru.sangel.zaya.ui.login

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.layout.windowInsetsBottomHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.arkivanov.decompose.extensions.compose.stack.Children
import com.arkivanov.decompose.extensions.compose.stack.animation.fade
import com.arkivanov.decompose.extensions.compose.stack.animation.scale
import com.arkivanov.decompose.extensions.compose.stack.animation.stackAnimation
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import ru.sangel.zaya.presentation.components.login.LoginComponent
import ru.sangel.zaya.ui.components.LoginImage
import ru.sangel.zaya.ui.components.OnboardingFirstCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginContainer(loginComponent: LoginComponent) {

    val stack by loginComponent.stack.subscribeAsState()

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
        ) {
            Box(
                modifier = Modifier
                    .weight(1f, true)
                    .background(
                        color = Color(0xFFF1C064),
                        shape = RoundedCornerShape(bottomEnd = 52.dp, bottomStart = 52.dp),
                    )
            ) {
                if (stack.active.instance is LoginComponent.Child.Onboarding) {
                    OnboardingFirstCard(
                        modifier = Modifier
                            .safeDrawingPadding()
                    )
                } else {
                    LoginImage()
                }
            }

            Children(
                stack = loginComponent.stack,
                animation = stackAnimation { _ ->
                    fade(tween())
                },
                modifier = Modifier
                    .animateContentSize(tween(400))
                    .height(
                        when (stack.active.instance) {
                            is LoginComponent.Child.Onboarding -> 200.dp
                            else -> 400.dp
                        }
                    )
                    .background(MaterialTheme.colorScheme.background)
                    .consumeWindowInsets(paddingValues)
            ) { stack ->
                when (val config = stack.instance) {
                    is LoginComponent.Child.Onboarding -> OnboardingScreen(component = config.onboardingComponent)
                    is LoginComponent.Child.SignIn -> SignInScreen(component = config.signInComponent)
                    is LoginComponent.Child.ConfirmCode -> ConfirmCodeScreen(component = config.confirmCodeComponent)
                    is LoginComponent.Child.SignUp -> {
                        ModalBottomSheet(
                            onDismissRequest = loginComponent::onBack,
                            windowInsets = WindowInsets(top = 0),
                            sheetState = rememberModalBottomSheetState(true),
                            dragHandle = {},
                            modifier = Modifier
                                .consumeWindowInsets(WindowInsets.safeDrawing)
                        ) {
                            SignUpScreen(
                                component = config.signUpComponent
                            )
                        }
                    }
                }
            }
            Spacer(
                modifier = Modifier
                    .windowInsetsBottomHeight(WindowInsets.safeDrawing)
            )
        }
    }
}