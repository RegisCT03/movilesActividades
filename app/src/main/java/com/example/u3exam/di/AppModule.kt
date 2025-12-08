package com.example.u3exam.di

import android.content.Context
import androidx.room.Room
import com.example.u3exam.data.DisneyApi
import com.example.u3exam.data.DisneyDao
import com.example.u3exam.data.DisneyDatabase
import com.example.u3exam.utils.Constants.BASE_URL
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Singleton
    @Provides
    fun provideDatabase(@ApplicationContext context: Context): DisneyDatabase {
        return Room.databaseBuilder(
            context,
            DisneyDatabase::class.java,
            "disney_db"
        ).build()
    }

    @Singleton
    @Provides
    fun provideDisneyDao(db: DisneyDatabase): DisneyDao = db.disneyDao()

    @Singleton
    @Provides
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Singleton
    @Provides
    fun provideDisneyApi(retrofit: Retrofit): DisneyApi {
        return retrofit.create(DisneyApi::class.java)
    }
}