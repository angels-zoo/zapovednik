package ru.sangel.zaya.widget

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.glance.ColorFilter
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.Image
import androidx.glance.ImageProvider
import androidx.glance.LocalContext
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.SizeMode
import androidx.glance.appwidget.appWidgetBackground
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxHeight
import androidx.glance.layout.padding
import androidx.glance.layout.size
import androidx.glance.layout.wrapContentSize
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextAlign
import androidx.glance.text.TextDefaults
import androidx.glance.unit.ColorProvider
import ru.sangel.common.ui.theme.color.FigmaColors
import ru.sangel.zaya.R
import ru.sangel.zaya.presentation.entities.SosState


class SosWidget : GlanceAppWidget() {

    override val sizeMode: SizeMode
        get() = SizeMode.Single

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            SosWidget(sosState = SosState.Idle, onSosClick = {}, onShareLocationClick = {})
        }
    }
}

@Composable
private fun SosWidget(
    sosState: SosState,
    onSosClick: () -> Unit,
    onShareLocationClick: () -> Unit,
    modifier: GlanceModifier = GlanceModifier
) {
    Row(
        modifier = modifier
            .appWidgetBackground()
            .wrapContentSize()
            .background(ImageProvider(R.drawable.bg_sos_widget))
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = GlanceModifier
                .fillMaxHeight()
                .background(ImageProvider(R.drawable.bg_sos_widget_wide_button))
                .padding(16.dp)
                .clickable(onSosClick),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(contentAlignment = Alignment.Center) {
                Image(
                    provider = ImageProvider(R.drawable.ic_circle),
                    contentDescription = "",
                    modifier = GlanceModifier.size(57.dp)
                )
                Text(
                    text = sosState.getTime() ?: "00:00",
                    style = TextDefaults.defaultTextStyle.copy(
                        color = ColorProvider(FigmaColors.major_white)
                    )
                )
            }
            Spacer(modifier = GlanceModifier.size(8.dp))
            Column {
                Text(
                    text = LocalContext.current.getString(R.string.call_savers),
                    style = TextDefaults.defaultTextStyle.copy(
                        fontWeight = FontWeight.Bold,
                        color = ColorProvider(FigmaColors.major_white)
                    )
                )
                Spacer(modifier = GlanceModifier.size(16.dp))
                Text(
                    text = LocalContext.current.getString(R.string.time_to_cancel_sos),
                    style = TextDefaults.defaultTextStyle.copy(
                        color = ColorProvider(FigmaColors.major_white)
                    )
                )
            }
        }
        Spacer(modifier = GlanceModifier.size(8.dp))
        Column(
            modifier = GlanceModifier
                .fillMaxHeight()
                .background(
                    imageProvider = ImageProvider(R.drawable.bg_sos_widget_short_button),
                    colorFilter = ColorFilter.tint(ColorProvider(FigmaColors.s_red))
                )
                .padding(12.dp)
                .clickable(onShareLocationClick),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(provider = ImageProvider(R.drawable.ic_location), contentDescription = "")
            Spacer(modifier = GlanceModifier.size(8.dp))
            Text(
                text = LocalContext.current.getString(R.string.share_location),
                style = TextDefaults.defaultTextStyle.copy(
                    textAlign = TextAlign.Center,
                    color = ColorProvider(FigmaColors.major_white)
                )
            )
        }
    }
}
