package ru.sangel.zaya.utils

import android.Manifest
import android.bluetooth.BluetoothManager
import android.content.Context
import android.content.pm.PackageManager


fun Context.isBluetoothAvailable(): Boolean{
    val bluetoothAdapter = getSystemService(BluetoothManager::class.java)
    return bluetoothAdapter.adapter != null
}

fun checkPermission(context: Context): Boolean {
    val permission = context.checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION)
    return permission == PackageManager.PERMISSION_GRANTED
}