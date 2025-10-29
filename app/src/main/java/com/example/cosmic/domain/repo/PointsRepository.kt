package com.example.cosmic.domain.repo

interface PointsRepository {
    fun addPoint(planetId: String,points: Int)
}