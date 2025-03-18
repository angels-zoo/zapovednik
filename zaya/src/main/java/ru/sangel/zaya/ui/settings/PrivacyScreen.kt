package ru.sangel.zaya.ui.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import ru.sangel.common.ui.theme.SangelTheme
import ru.sangel.zaya.R
import ru.sangel.zaya.presentation.components.main.settings.privacy.PrivacyComponent

@Composable
fun PrivacyScreen(component: PrivacyComponent) {

    val model by component.model.subscribeAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = 16.dp, horizontal = 22.dp)
    ) {
        Text(
            text = stringResource(R.string.who_can_see_your_geo)
        )
        Spacer(modifier = Modifier.height(32.dp))
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(space = 16.dp),
            ) {
                Text(text = stringResource(R.string.fav_contacts))
                Text(
                    text = model.contactsPreviewText,
                    style = SangelTheme.textStyles.forComments,
                    color = SangelTheme.colors.greySymbols
                )
            }
            Switch(
                checked = model.isFavContactsSeeGeo,
                onCheckedChange = { component.switchFavContactsSeeGeo() }
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(space = 8.dp),
            ) {
                Text(text = stringResource(R.string.all_around))
                Text(
                    text = stringResource(R.string.all_around_caption),
                    style = SangelTheme.textStyles.forComments,
                    color = SangelTheme.colors.greySymbols
                )
            }
            Switch(
                checked = model.isNearbyUsersSeeGeo,
                onCheckedChange = { component.switchNearbyUsersSeeGeo() }
            )
        }
    }
}

@Preview(device = "id:pixel_3a")
@Preview(device = "id:Nexus One")
@Preview(device = "id:Galaxy Nexus")
@Preview(device = "id:Nexus 4")
@Preview(device = "id:pixel_fold")
@Composable
private fun PrivacyScreenPreview() {
    SangelTheme(darkTheme = false) {
        Surface {
            PrivacyScreen(
                component = object : PrivacyComponent {
                    override val model: Value<PrivacyComponent.Model> = MutableValue(
                        PrivacyComponent.Model()
                    )

                    override fun switchFavContactsSeeGeo() {
                        TODO("Not yet implemented")
                    }

                    override fun switchNearbyUsersSeeGeo() {
                        TODO("Not yet implemented")
                    }

                }
            )
        }
    }
}
