package ru.sangel.zaya.utils

import android.content.Context
import androidx.annotation.DrawableRes
import com.yandex.mapkit.map.IconStyle
import com.yandex.mapkit.map.PlacemarkMapObject
import com.yandex.mapkit.map.RotationType
import com.yandex.runtime.image.ImageProvider

object MapObject {
    fun onObjectAdded(p0: PlacemarkMapObject, context: Context, @DrawableRes resourceId: Int) {
        p0.setIcon(
            ImageProvider.fromResource(
                context,
                resourceId,
            ),
            IconStyle().setScale(0.5f),
        )
    }

    fun onObjectUpdated(
        p0: PlacemarkMapObject,
        context: Context,
        @DrawableRes resourceId: Int
    ) {
        p0.setIcon(
            ImageProvider.fromResource(context, resourceId),
            IconStyle()
                .setScale(0.5f)
                .setRotationType(RotationType.ROTATE),
        )
    }
}