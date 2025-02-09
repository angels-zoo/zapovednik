package ru.sangel.zaya.ui.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.sangel.zaya.R
import ru.sangel.zaya.ui.components.SangelButtonWideGreen
import ru.sangel.common.ui.theme.SangelTheme
import ru.sangel.zaya.presentation.components.login.onboarding.OnboardingComponent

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
            Text(stringResource(R.string.start))
            Spacer(modifier = Modifier.size(16.dp))
            Image(
                painterResource(id = R.drawable.ic_arrow),
                null,
                modifier = Modifier.width(32.dp),
            )
        }
    }
}

@Preview(device = "id:pixel_8")
@Preview(device = "id:Nexus 4")
@Preview(device = "id:pixel_3a")
@Preview(device = "id:Nexus One")
@Preview(device = "id:Galaxy Nexus")
@Preview(device = "id:pixel_fold")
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