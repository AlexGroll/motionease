package com.motionease.core.filter

class LowPassFilter(private var alpha: Float = 0.15f) {
    private var last = FloatArray(3)

    fun filter(input: FloatArray): FloatArray {
        for (i in input.indices) {
            last[i] = last[i] + alpha * (input[i] - last[i])
        }
        return last.clone()
    }

    fun reset() { last = FloatArray(3) }
}
