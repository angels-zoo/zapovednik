package ru.sangel.zaya.ui.login

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.windowInsetsBottomHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.arkivanov.decompose.extensions.compose.stack.Children
import com.arkivanov.decompose.extensions.compose.stack.animation.fade
import com.arkivanov.decompose.extensions.compose.stack.animation.stackAnimation
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import ru.sangel.zaya.presentation.components.login.LoginComponent
import ru.sangel.zaya.ui.components.LoginImage
import ru.sangel.zaya.ui.components.OnboardingFirstCard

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

            val screenHeight = LocalConfiguration.current.screenHeightDp.dp +
                    paddingValues.calculateTopPadding() + paddingValues.calculateBottomPadding()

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
                            is LoginComponent.Child.SignUp -> screenHeight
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
                    is LoginComponent.Child.SignUp -> SignUpScreen(
                        component = config.signUpComponent,
                        paddingValues = paddingValues
                    )
                }
            }
            Spacer(
                modifier = Modifier
                    .windowInsetsBottomHeight(WindowInsets.safeDrawing)
            )
        }
    }
}