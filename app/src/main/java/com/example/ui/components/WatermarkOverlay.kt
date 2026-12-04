package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun WatermarkOverlay(
    viewerEmail: String,
    viewerId: String,
    modifier: Modifier = Modifier
) {
    val density = LocalDensity.current
    val textPaint = android.graphics.Paint().apply {
        color = Color(0x1F0284C7).toArgb() // Translucent watermarking blue
        textSize = with(density) { 15.sp.toPx() }
        isAntiAlias = true
        isFakeBoldText = true
    }

    val dateStr = SimpleDateFormat("MMM dd, yyyy HH:mm", Locale.US).format(Date())
    val watermarkText = "CONFIDENTIAL VIEW | $viewerEmail | $dateStr | ID: $viewerId"

    Canvas(modifier = modifier.fillMaxSize()) {
        val stepX = 350f
        val stepY = 250f

        drawContext.canvas.nativeCanvas.save()
        drawContext.canvas.nativeCanvas.rotate(-30f, size.width / 2f, size.height / 2f)

        var y = -size.height
        while (y < size.height * 2) {
            var x = -size.width
            while (x < size.width * 2) {
                drawContext.canvas.nativeCanvas.drawText(
                    watermarkText,
                    x,
                    y,
                    textPaint
                )
                x += stepX
            }
            y += stepY
        }
        drawContext.canvas.nativeCanvas.restore()
    }
}
