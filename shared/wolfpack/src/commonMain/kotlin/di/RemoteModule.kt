package di

import data.remote.source.SettingsSource
import data.remote.source.SettingsSourceImpl
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val sourceModule = module {
    singleOf(::SettingsSourceImpl) bind SettingsSource::class
}