package ru.sangel.zaya.data.users.user_local

import android.content.Context
import android.content.SharedPreferences
import android.net.Uri
import androidx.core.content.edit
import ru.sangel.zaya.utils.getImageFilePath
import ru.sangel.zaya.utils.saveImageFromUri
import androidx.core.net.toUri

class UserLocalRepositoryImpl(
    private val context: Context,
    private val sp: SharedPreferences = context.getSharedPreferences(
        "user_local",
        Context.MODE_PRIVATE
    )
) : UserLocalRepository {

    override suspend fun getMyUser(): UserLocal {
        val name = sp.getString("user_name", null)
        val surname = sp.getString("user_surname", null)
        val imageFilePath = getImageFilePath(context)
        return UserLocal(
            name = name,
            surname = surname,
            imageFilePath = imageFilePath
        )
    }

    override fun setUserName(name: String): Boolean {
        sp.edit { putString("user_name", name) }
        return true
    }

    override fun setUserSurname(surname: String): Boolean {
        sp.edit { putString("user_surname", surname) }
        return true
    }

    override fun setUserImage(imageUri: String): Boolean {
        return saveImageFromUri(context, imageUri.toUri())
    }

}