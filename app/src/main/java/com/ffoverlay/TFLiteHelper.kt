package com.ffoverlay

import android.content.Context
import android.graphics.Bitmap
import android.graphics.RectF
import org.tensorflow.lite.support.image.TensorImage
import org.tensorflow.lite.task.vision.detector.ObjectDetector

class TFLiteHelper(context: Context) {

    private val detector: ObjectDetector = ObjectDetector.createFromFileAndOptions(
        context,
        "efficientdet_lite0.tflite",
        ObjectDetector.ObjectDetectorOptions.builder()
            .setScoreThreshold(0.5f)
            .setMaxResults(10)
            .build()
    )

    fun detect(bitmap: Bitmap): List<Box> {
        val image = TensorImage.fromBitmap(bitmap)
        val results = detector.detect(image)
        val boxes = mutableListOf<Box>()
        for (detection in results) {
            val rect: RectF = detection.boundingBox
            val score = detection.categories.firstOrNull()?.score ?: 0f
            boxes.add(Box(rect.left, rect.top, rect.right, rect.bottom, score))
        }
        return boxes
    }

    data class Box(
        val left: Float,
        val top: Float,
        val right: Float,
        val bottom: Float,
        val score: Float
    )
}
