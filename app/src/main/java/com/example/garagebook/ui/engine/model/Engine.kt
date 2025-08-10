package com.example.garagebook.ui.engine.model

data class Engine(
    val engineName: String,
    val displacement: Double,
    val cylinders: Int,
    val cylinderConfig: String,
    val fuelType: String,
    val induction: String,
    val bore: Double,
    val stroke: Double,
    val productionYear: Int,
    val imagePath: String?,
    val compressionRatio: Double
)