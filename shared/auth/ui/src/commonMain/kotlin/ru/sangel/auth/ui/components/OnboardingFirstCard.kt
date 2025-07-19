package ru.sangel.auth.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import sangel.shared.auth.ui.generated.resources.Res
import ru.sangel.common.ui.theme.SangelTheme
import sangel.shared.auth.ui.generated.resources.ic_first_onboarding

@Composable
fun OnboardingFirstCard(
    paddingValues: PaddingValues,
    modifier: Modifier = Modifier
) {
    Image(
        painterResource(Res.drawable.ic_first_onboarding),
        null,
        modifier = modifier
            .fillMaxWidth()
            .safeDrawingPadding()
            .padding(paddingValues)
    )
}

@Preview
@Composable
private fun PreviewOnboardingFirstCard() {
    SangelTheme {
        OnboardingFirstCard(PaddingValues(16.dp))
    }
}
