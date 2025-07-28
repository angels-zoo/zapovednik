package di

import org.koin.dsl.module

val wolfpackCommonModule = module {
    includes(
        sourceModule
    )
}