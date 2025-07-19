package ru.sangel.auth.ui.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview
import ru.sangel.common.ui.theme.SangelTheme
import ru.sangel.common.ui.theme.buttons.SangelButtonWideGreen
import org.jetbrains.compose.resources.stringResource
import ru.sangel.auth.ui.onboarding.component.OnboardingComponent
import sangel.shared.auth.ui.generated.resources.Res
import sangel.shared.auth.ui.generated.resources.start

@Composable
fun OnboardingScreen(component: OnboardingComponent) {
    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        SangelButtonWideGreen(
            onClick = component::toSignIn,
            modifier = Modifier
        ) {
            Text(stringResource(Res.string.start))
            Spacer(modifier = Modifier.size(16.dp))
            Image(
                imageVector = Icons.Filled.ArrowForward,
                contentDescription = null,
                modifier = Modifier.size(32.dp),
                colorFilter = ColorFilter.tint(SangelTheme.colors.majorWhite)
            )
        }
    }
}

@Preview
@Composable
private fun PreviewOnboardingScreen() {
    SangelTheme {
        Surface {
            OnboardingScreen(
                object : OnboardingComponent {
                    override fun toSignIn() {}
                }
            )
        }
    }
}
