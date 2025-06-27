package ru.sangel.auth.domain.zaya.di

import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module
import ru.sangel.auth.domain.AuthRepositoryImpl
import ru.sangel.auth.contract.AuthRepository
import ru.sangel.auth.domain.AuthSource
import ru.sangel.auth.domain.zaya.ZayaKtorfitAuthSource

val zayaAuthModule = module {
    singleOf(::AuthRepositoryImpl) bind AuthRepository::class
    singleOf(::ZayaKtorfitAuthSource) bind AuthSource::class
}