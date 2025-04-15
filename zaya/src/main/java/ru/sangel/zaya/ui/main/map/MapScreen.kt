package ru.sangel.zaya.ui.main.map

import android.Manifest
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidViewBinding
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import ru.sangel.zaya.R
import ru.sangel.zaya.databinding.FragmentContainerBinding
import ru.sangel.zaya.presentation.components.main.map.HelpVictimDialogComponent
import ru.sangel.zaya.presentation.components.main.map.MapComponent

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun MapScreen(
    component: MapComponent
) {
    val contactPermission =
        rememberPermissionState(permission = Manifest.permission.ACCESS_COARSE_LOCATION)
    if (!contactPermission.status.isGranted) {
        LaunchedEffect(Unit) {
            contactPermission.launchPermissionRequest()
        }
    }
    val state = component.model.subscribeAsState().value
    Box(modifier = Modifier.fillMaxSize()) {
        AndroidViewBinding(FragmentContainerBinding::inflate, modifier = Modifier) {
            root.getFragment<MapFragment>().setOnPointerClickListener { mapObject, _ ->
                if ((mapObject.userData as? String) == null) {
                    return@setOnPointerClickListener false
                }
                component.onMapPointClick(mapObject.userData as String)
                return@setOnPointerClickListener true
            }
        }

        val dialogSlot by component.helpVictimDialogSlot.subscribeAsState()
        dialogSlot.child?.instance?.let { dialogComponent: HelpVictimDialogComponent ->
            AlertDialog(
                onDismissRequest = { dialogComponent.closeDialog() },
                title = { Text(stringResource(R.string.user_in_danger)) },
                confirmButton = {
                    TextButton(onClick = { dialogComponent.closeDialog() }) {
                        Text(stringResource(R.string.help))
                    }
                }
            )
        }

        Column(
            modifier =
                Modifier
                    .align(Alignment.CenterEnd)
                    .padding(16.dp)
                    .background(MaterialTheme.colorScheme.background, CircleShape)
                    .width(42.dp)
                    .padding(horizontal = 8.dp)
                    .align(Alignment.Center),
        ) {
            IconButton(
                onClick = component::plusZoom,
                modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_map_plus),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                )
            }
            HorizontalDivider()
            IconButton(
                onClick = component::minusZoom,
                modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_minus),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                )
            }
        }
        Row(
            modifier =
                Modifier
                    .padding(horizontal = 16.dp, vertical = 16.dp)
                    .align(Alignment.BottomEnd)
                    .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.End,
        ) {
            MapCornerButton(painterResource(id = R.drawable.ic_find_me), component::cameraToUser)
        }
    }
}

@Composable
private fun MapCornerButton(
    image: Painter,
    onClick: () -> Unit,
) {
    IconButton(
        onClick = onClick,
        modifier =
            Modifier
                .size(42.dp)
                .background(MaterialTheme.colorScheme.background, CircleShape),
    ) {
        Image(
            painter = image,
            contentDescription = null,
        )
    }
}
