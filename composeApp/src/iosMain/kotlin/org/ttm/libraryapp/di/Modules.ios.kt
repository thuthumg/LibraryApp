package org.ttm.libraryapp.di

import org.koin.core.module.Module
import org.koin.dsl.module
import org.ttm.libraryapp.core.persistence.DatabaseFactory

actual val platformModule: Module
    get() = module {
        single { DatabaseFactory() }
    }