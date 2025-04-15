package ru.sangel.zaya.ui.main.map

import android.content.Context
import android.graphics.Bitmap
import androidx.core.content.ContextCompat
import com.yandex.mapkit.geometry.Circle
import com.yandex.mapkit.geometry.Point
import com.yandex.mapkit.map.CircleMapObject
import com.yandex.mapkit.map.IconStyle
import com.yandex.mapkit.map.Map
import com.yandex.mapkit.map.PlacemarkMapObject
import com.yandex.mapkit.map.TextStyle
import com.yandex.runtime.image.ImageProvider
import ru.sangel.zaya.R
import ru.sangel.zaya.presentation.entities.MapMarkerUiEntity

fun PlacemarkMapObject.setupNearUser(
    context: Context,
    location: Point,
    userId: String,
    userImage: Bitmap?,
    name: String,
): PlacemarkMapObject {
    geometry = location
    if (userImage == null) {
        setIcon(
            ImageProvider.fromResource(
                context,
                R.drawable.ic_map_pin,
            ),
            IconStyle().setScale(0.5f),
        )
    } else {
        setIcon(
            ImageProvider.fromBitmap(userImage),
            IconStyle().setScale(0.5f),
        )
    }
    userData = userId
    setText(
        name,
        TextStyle().apply {
            placement = TextStyle.Placement.BOTTOM
        },
    )
    return this
}

fun PlacemarkMapObject.assignPlacemarkIcon(context: Context) {
    this.setIcon(
        ImageProvider.fromResource(
            context,
            R.drawable.event_alarm,
        ),
        IconStyle().setScale(0.5f)
    )
}