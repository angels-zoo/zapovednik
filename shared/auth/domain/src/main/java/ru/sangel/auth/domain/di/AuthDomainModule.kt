package ru.sangel.auth.domain.di

import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module
import ru.sangel.auth.contract.AuthRepository
import ru.sangel.auth.domain.AuthRepositoryImpl
import ru.sangel.auth.domain.AuthSource
import ru.sangel.auth.domain.KtorfitAuthSource

val authDomainModule = module {
    singleOf(::AuthRepositoryImpl) bind AuthRepository::class
    singleOf(::KtorfitAuthSource) bind AuthSource::class
}
