package com.motionease.core.profile

enum class VehicleType { CAR, TRAIN, SHIP, AIRPLANE, BUS }

data class VehicleProfile(
    val type: VehicleType,
    val gainLateral: Float,
    val gainLongitudinal: Float,
    val gainVertical: Float,
    val smoothing: Float,
    val threshold: Float
) {
    companion object {
        val defaults = mapOf(
            VehicleType.CAR      to VehicleProfile(VehicleType.CAR,      1.2f, 1.0f, 0.3f, 0.15f, 0.3f),
            VehicleType.TRAIN    to VehicleProfile(VehicleType.TRAIN,    0.6f, 0.8f, 0.5f, 0.25f, 0.2f),
            VehicleType.SHIP     to VehicleProfile(VehicleType.SHIP,     0.8f, 0.6f, 1.0f, 0.35f, 0.15f),
            VehicleType.AIRPLANE to VehicleProfile(VehicleType.AIRPLANE, 0.4f, 0.5f, 0.8f, 0.20f, 0.25f),
            VehicleType.BUS      to VehicleProfile(VehicleType.BUS,      1.0f, 0.9f, 0.4f, 0.20f, 0.25f)
        )
    }
}
