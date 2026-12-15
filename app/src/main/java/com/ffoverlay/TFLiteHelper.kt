package com.ffoverlay

import android.content.Context
import android.graphics.Bitmap
import org.tensorflow.lite.task.vision.detector.ObjectDetector
import org.tensorflow.lite.support.image.TensorImage

class TFLiteHelper(context: Context) {

    private val detector: ObjectDetector = ObjectDetector.createFromFileAndOptions(
        context,
        "ssd_mobilenet.tflite",
        ObjectDetector.ObjectDetectorOptions.builder()
            .setScoreThreshold(0.5f)
            .setMaxResults(10)
            .build()
    )

    fun detect(bitmap: Bitmap): List<Box> {
        val image = TensorImage.fromBitmap(bitmap)
        val results = detector.detect(image)
        return results.flatMap { r ->
            r.boundingBoxes.map { box ->
                Box(box.left, box.top, box.right, box.bottom, r.categories.firstOrNull()?.score ?: 0f)
            }
        }
    }

    data class Box(val left: Float, val top: Float, val right: Float, val bottom: Float, val score: Float)
}
