package com.example.cosmic.di

import com.example.cosmic.data.repo_impl.AuthRepositoryImpl
import com.example.cosmic.data.repo_impl.FavoriteRepositoryImpl
import com.example.cosmic.data.repo_impl.HomeRepositoryImpl
import com.example.cosmic.data.repo_impl.PlanetDataRepositoryImpl
import com.example.cosmic.data.repo_impl.PointsRepositoryImpl
import com.example.cosmic.data.repo_impl.ProfileRepositoryImpl
import com.example.cosmic.domain.repo.AuthRepository
import com.example.cosmic.domain.repo.FavoritesRepository
import com.example.cosmic.domain.repo.HomeRepository
import com.example.cosmic.domain.repo.PlanetDataRepository
import com.example.cosmic.domain.repo.PointsRepository
import com.example.cosmic.domain.repo.ProfileRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindAuthRepository(authRepositoryImpl: AuthRepositoryImpl): AuthRepository

    @Binds
    abstract fun bindHomeRepository(homeRepositoryImpl: HomeRepositoryImpl): HomeRepository

    @Binds
    abstract fun bindPlanetDataRepository(planetDataRepositoryImpl: PlanetDataRepositoryImpl): PlanetDataRepository

    @Binds
    abstract fun bindFavoritesRepository(favoriteRepositoryImpl: FavoriteRepositoryImpl): FavoritesRepository
    @Binds
    abstract fun bindPointsRepository(pointsRepositoryImpl: PointsRepositoryImpl): PointsRepository
    @Binds
    abstract fun bindProfileRepository(profileRepositoryImpl: ProfileRepositoryImpl): ProfileRepository
}