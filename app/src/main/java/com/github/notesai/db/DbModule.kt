package com.github.notesai.db

import android.content.Context
import androidx.room.Room
import com.github.notesai.dao.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class DbModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context) = Room.databaseBuilder(
        context,
        AppDatabase::class.java,
        "contactDb"
    ).build()

    @Provides
    @Singleton
    fun provideDao(db: AppDatabase) = db.noteDao()

}