package com.example.cosmic.other.states

import com.example.cosmic.domain.model.get_planet.PlanetListItem

sealed class DataState<T>{
    data class Success<T>(val data: T): DataState<T>()
    data class Error<T>(val e: Exception): DataState<T>()
    object Loading: DataState<Nothing>()
}