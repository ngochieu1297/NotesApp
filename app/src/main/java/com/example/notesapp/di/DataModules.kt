package com.example.notesapp.di

import android.content.Context
import androidx.room.Room
import com.example.notesapp.data.local.NoteDao
import com.example.notesapp.data.local.NoteDatabase
import com.example.notesapp.data.repository.NoteRepositoryImpl
import com.example.notesapp.domain.mapper.LocalNoteMapper
import com.example.notesapp.domain.mapper.LocalNoteMapperImpl
import com.example.notesapp.domain.repository.NoteRepository
import com.example.notesapp.domain.usecase.DeleteNoteUseCase
import com.example.notesapp.domain.usecase.DeleteNoteUseCaseImpl
import com.example.notesapp.domain.usecase.GetAllNotesUseCase
import com.example.notesapp.domain.usecase.GetAllNotesUseCaseImpl
import com.example.notesapp.domain.usecase.UpsertNoteUseCase
import com.example.notesapp.domain.usecase.UpsertNoteUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Singleton
    @Binds
    abstract fun bindNoteRepository(
        repository: NoteRepositoryImpl,
    ): NoteRepository
}

@Module
@InstallIn(SingletonComponent::class)
abstract class UseCaseModule {
    @Singleton
    @Binds
    abstract fun bindDeleteNoteUseCase(
        useCase: DeleteNoteUseCaseImpl,
    ): DeleteNoteUseCase

    @Singleton
    @Binds
    abstract fun bindGetAllNotesUseCase(
        useCase: GetAllNotesUseCaseImpl,
    ): GetAllNotesUseCase

    @Singleton
    @Binds
    abstract fun bindUpsertNoteUseCase(
        useCase: UpsertNoteUseCaseImpl,
    ): UpsertNoteUseCase
}

@Module
@InstallIn(SingletonComponent::class)
abstract class MapperModule {
    @Binds
    abstract fun bindLocalNoteMapper(
        mapper: LocalNoteMapperImpl,
    ): LocalNoteMapper
}

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModules {
    @Singleton
    @Provides
    fun providesDatabase(@ApplicationContext context: Context): NoteDatabase {
        return Room.databaseBuilder(
            context.applicationContext,
            NoteDatabase::class.java,
            "Note.db",
        ).build()
    }

    @Provides
    fun providesNoteDao(database: NoteDatabase): NoteDao = database.noteDao()
}
