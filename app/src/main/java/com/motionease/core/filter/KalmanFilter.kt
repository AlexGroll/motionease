package com.motionease.core.filter

class KalmanFilter(
    private val processNoise: Float = 0.01f,
    private val measurementNoise: Float = 0.1f
) {
    private var estimate = FloatArray(3)
    private var errorCovariance = FloatArray(3) { 1f }

    fun filter(measurement: FloatArray): FloatArray {
        val result = FloatArray(3)
        for (i in measurement.indices) {
            errorCovariance[i] += processNoise
            val kalmanGain = errorCovariance[i] / (errorCovariance[i] + measurementNoise)
            estimate[i] += kalmanGain * (measurement[i] - estimate[i])
            errorCovariance[i] *= (1 - kalmanGain)
            result[i] = estimate[i]
        }
        return result
    }

    fun reset() {
        estimate = FloatArray(3)
        errorCovariance = FloatArray(3) { 1f }
    }
}
