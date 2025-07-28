package presentation.screens.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import presentation.components.root.main.settings.root.SettingsRootComponent
import ru.sangel.common.ui.theme.SangelTheme
import sangel.shared.wolfpack.generated.resources.Res
import sangel.shared.wolfpack.generated.resources.about_app
import sangel.shared.wolfpack.generated.resources.account

@Composable
fun SettingsRootScreen(
    component: SettingsRootComponent
) {
    Column {
        SettingsButton(
            text = stringResource(Res.string.account),
            icon = Icons.Default.AccountBox,
            onClick = component::navigateToAccount
        )
        SettingsButton(
            text = stringResource(Res.string.about_app),
            icon = Icons.Default.Home,
            onClick = component::navigateToAbout
        )
    }
}

@Composable
private fun SettingsButton(
    text: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    val shape = MaterialTheme.shapes.medium
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(color = SangelTheme.colors.greyLight, shape = shape)
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(space = 16.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = text,
                modifier = Modifier.size(28.dp),
                tint = SangelTheme.colors.sGreen
            )
            Text(
                text = text,
                style = SangelTheme.textStyles.minorTxt.copy(color = SangelTheme.colors.majorBlack)
            )
        }
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = SangelTheme.colors.greySymbols
        )
    }
}

@Preview
@Composable
private fun SettingsButtonPreview() {
    SangelTheme {
        SettingsButton(
            text = "О приложении",
            icon = Icons.Default.Home,
            onClick = {}
        )
    }
}