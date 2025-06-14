package ru.sangel.zaya.data.users.user_local

import android.net.Uri

data class UserLocal(
    val name: String? = null,
    val surname: String? = null,
    val imageFilePath: String? = null
)

interface UserLocalRepository {
    suspend fun getMyUser() : UserLocal
    fun setUserName(name: String): Boolean
    fun setUserSurname(surname: String): Boolean
    fun setUserImage(imageUri: Uri): Boolean
}