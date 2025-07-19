package ru.sangel.auth.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import org.jetbrains.compose.resources.painterResource
import androidx.compose.ui.unit.dp
import sangel.shared.auth.ui.generated.resources.Res
import sangel.shared.auth.ui.generated.resources.ic_login_background


@Composable
fun LoginImage(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(Res.drawable.ic_login_background),
        contentDescription = null,
        contentScale = ContentScale.Crop,
        modifier = modifier
            .fillMaxSize()
            .clip(
                RoundedCornerShape(bottomStart = 52.dp, bottomEnd = 52.dp),
            )
    )
}
