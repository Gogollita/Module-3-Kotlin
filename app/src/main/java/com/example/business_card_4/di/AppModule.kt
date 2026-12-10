package com.example.business_card_4.di

import com.example.business_card_4.data.local.TodoJsonDataSource
import com.example.business_card_4.data.repository.TodoRepositoryImpl
import com.example.business_card_4.domain.repository.TodoRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class) //все зависимости активны на протяжении работы приложения
object AppModule {

    @Provides
    @Singleton //на протяяжении всего цикла работы будет всего один экземпляр
    fun provideTodoRepository(dataSource: TodoJsonDataSource): TodoRepository {
        return TodoRepositoryImpl(dataSource)
    }
}