package com.example.cosmic.domain.usecases.home

import com.example.cosmic.domain.model.User
import com.example.cosmic.domain.repo.HomeRepository
import com.example.cosmic.other.states.DataState
import javax.inject.Inject

class GetUserUseCase @Inject constructor(
    private val homeRepository: HomeRepository
) {

    suspend operator fun invoke(): DataState<User>{
        return homeRepository.getProfile()
    }

}