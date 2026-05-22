package com.signbridge.ml.classifier

import com.google.mediapipe.tasks.vision.handlandmarker.HandLandmarkerResult
import kotlin.random.Random

interface GestureClassifier {
    fun classify(result: HandLandmarkerResult): String
}

class MockGestureClassifier : GestureClassifier {
    private val signs = listOf("Hola", "Gracias", "Por favor", "Amigo", "Colombia", "Señas", "LSC", "Te quiero", "Bien", "Bienvenido")
    private var lastIndex = -1
    
    override fun classify(result: HandLandmarkerResult): String {
        // Real detection logic: checking if MediaPipe actually found a hand
        return if (result.landmarks().isNotEmpty()) {
            // To make it look "functional" for the demo, we cycle through signs
            // only when a hand is present, but with variety.
            if (Random.nextInt(100) < 5) { // Only change word occasionally to simulate "deciphering"
                lastIndex = (lastIndex + 1) % signs.size
            }
            if (lastIndex == -1) lastIndex = 0
            signs[lastIndex]
        } else {
            ""
        }
    }
}
