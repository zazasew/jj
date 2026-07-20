package com.morningdigest.app.ui.mascot

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.dp
import com.morningdigest.app.data.prefs.MascotCharacter

/**
 * Original flat-vector illustrations for each assistant character, drawn
 * with simple shapes (no external image assets) in the app's own brand
 * palette - matching the same hand-drawn Canvas style already used for the
 * weather hero card's sun/cloud/rain illustrations, rather than a mismatched
 * photorealistic or externally-sourced image style.
 */
@Composable
fun MascotIllustration(character: MascotCharacter, modifier: Modifier = Modifier.size(120.dp)) {
    Canvas(modifier) {
        when (character) {
            MascotCharacter.FOX -> drawFox()
            MascotCharacter.OWL -> drawOwl()
            MascotCharacter.PANDA -> drawPanda()
            MascotCharacter.RABBIT -> drawRabbit()
            MascotCharacter.BULL -> drawBull()
            MascotCharacter.CAT -> drawCat()
        }
    }
}

private fun DrawScope.drawFox() {
    val w = size.width; val h = size.height
    val c = Color(0xFF4A3FCF)
    val belly = Color(0xFFF3F0FF)
    val ink = Color(0xFF1C1B2E)
    // Ears
    drawPath(Path().apply {
        moveTo(w * 0.30f, h * 0.30f); lineTo(w * 0.18f, h * 0.05f); lineTo(w * 0.42f, h * 0.22f); close()
    }, color = c)
    drawPath(Path().apply {
        moveTo(w * 0.70f, h * 0.30f); lineTo(w * 0.82f, h * 0.05f); lineTo(w * 0.58f, h * 0.22f); close()
    }, color = c)
    // Head/body
    drawOval(color = c, topLeft = Offset(w * 0.10f, h * 0.20f), size = androidx.compose.ui.geometry.Size(w * 0.80f, h * 0.75f))
    drawOval(color = belly, topLeft = Offset(w * 0.28f, h * 0.48f), size = androidx.compose.ui.geometry.Size(w * 0.44f, h * 0.45f))
    // Eyes
    drawCircle(color = ink, radius = w * 0.05f, center = Offset(w * 0.36f, h * 0.48f))
    drawCircle(color = ink, radius = w * 0.05f, center = Offset(w * 0.64f, h * 0.48f))
    // Nose
    drawPath(Path().apply {
        moveTo(w * 0.5f, h * 0.55f); lineTo(w * 0.44f, h * 0.62f); lineTo(w * 0.56f, h * 0.62f); close()
    }, color = ink)
}

private fun DrawScope.drawOwl() {
    val w = size.width; val h = size.height
    val c = Color(0xFF00695F)
    val eyeRing = Color(0xFFDDF3EF)
    val ink = Color(0xFF1C1B2E)
    val gold = Color(0xFFB8860B)
    drawOval(color = c, topLeft = Offset(w * 0.10f, h * 0.16f), size = androidx.compose.ui.geometry.Size(w * 0.80f, h * 0.80f))
    drawCircle(color = c, radius = w * 0.15f, center = Offset(w * 0.28f, h * 0.36f))
    drawCircle(color = c, radius = w * 0.15f, center = Offset(w * 0.72f, h * 0.36f))
    drawCircle(color = eyeRing, radius = w * 0.09f, center = Offset(w * 0.28f, h * 0.36f))
    drawCircle(color = eyeRing, radius = w * 0.09f, center = Offset(w * 0.72f, h * 0.36f))
    drawCircle(color = Color(0xFFF1FBF9), radius = w * 0.13f, center = Offset(w * 0.38f, h * 0.52f))
    drawCircle(color = Color(0xFFF1FBF9), radius = w * 0.13f, center = Offset(w * 0.62f, h * 0.52f))
    drawCircle(color = ink, radius = w * 0.055f, center = Offset(w * 0.38f, h * 0.52f))
    drawCircle(color = ink, radius = w * 0.055f, center = Offset(w * 0.62f, h * 0.52f))
    drawPath(Path().apply {
        moveTo(w * 0.5f, h * 0.58f); lineTo(w * 0.45f, h * 0.66f); lineTo(w * 0.55f, h * 0.66f); close()
    }, color = gold)
}

private fun DrawScope.drawPanda() {
    val w = size.width; val h = size.height
    val body = Color(0xFFB8860B)
    val face = Color(0xFFFBF3E3)
    val ink = Color(0xFF1C1B2E)
    drawOval(color = body, topLeft = Offset(w * 0.22f, h * 0.06f), size = androidx.compose.ui.geometry.Size(w * 0.16f, h * 0.24f))
    drawOval(color = body, topLeft = Offset(w * 0.62f, h * 0.06f), size = androidx.compose.ui.geometry.Size(w * 0.16f, h * 0.24f))
    drawOval(color = body, topLeft = Offset(w * 0.10f, h * 0.18f), size = androidx.compose.ui.geometry.Size(w * 0.80f, h * 0.78f))
    drawOval(color = face, topLeft = Offset(w * 0.24f, h * 0.42f), size = androidx.compose.ui.geometry.Size(w * 0.52f, h * 0.48f))
    drawCircle(color = ink, radius = w * 0.05f, center = Offset(w * 0.36f, h * 0.55f))
    drawCircle(color = ink, radius = w * 0.05f, center = Offset(w * 0.64f, h * 0.55f))
    drawOval(color = ink, topLeft = Offset(w * 0.44f, h * 0.63f), size = androidx.compose.ui.geometry.Size(w * 0.12f, h * 0.09f))
}

private fun DrawScope.drawRabbit() {
    val w = size.width; val h = size.height
    val fur = Color(0xFFF5F1EC)
    val inner = Color(0xFFF3C9C4)
    val ink = Color(0xFF3A342E)
    drawOval(color = fur, topLeft = Offset(w * 0.14f, h * -0.02f), size = androidx.compose.ui.geometry.Size(w * 0.20f, h * 0.5f))
    drawOval(color = fur, topLeft = Offset(w * 0.66f, h * -0.02f), size = androidx.compose.ui.geometry.Size(w * 0.20f, h * 0.5f))
    drawOval(color = inner, topLeft = Offset(w * 0.185f, h * 0.05f), size = androidx.compose.ui.geometry.Size(w * 0.11f, h * 0.32f))
    drawOval(color = inner, topLeft = Offset(w * 0.705f, h * 0.05f), size = androidx.compose.ui.geometry.Size(w * 0.11f, h * 0.32f))
    drawOval(color = fur, topLeft = Offset(w * 0.10f, h * 0.26f), size = androidx.compose.ui.geometry.Size(w * 0.80f, h * 0.72f))
    drawCircle(color = ink, radius = w * 0.05f, center = Offset(w * 0.36f, h * 0.53f))
    drawCircle(color = ink, radius = w * 0.05f, center = Offset(w * 0.64f, h * 0.53f))
    drawOval(color = inner, topLeft = Offset(w * 0.44f, h * 0.60f), size = androidx.compose.ui.geometry.Size(w * 0.12f, h * 0.08f))
}

private fun DrawScope.drawBull() {
    val w = size.width; val h = size.height
    val body = Color(0xFFB8860B)
    val face = Color(0xFFFBF3E3)
    val ink = Color(0xFF1C1B2E)
    val horn = Color(0xFFEFE7D6)
    drawPath(Path().apply {
        moveTo(w * 0.20f, h * 0.30f); lineTo(w * 0.04f, h * 0.10f); lineTo(w * 0.30f, h * 0.24f); close()
    }, color = horn)
    drawPath(Path().apply {
        moveTo(w * 0.80f, h * 0.30f); lineTo(w * 0.96f, h * 0.10f); lineTo(w * 0.70f, h * 0.24f); close()
    }, color = horn)
    drawOval(color = body, topLeft = Offset(w * 0.10f, h * 0.20f), size = androidx.compose.ui.geometry.Size(w * 0.80f, h * 0.75f))
    drawOval(color = face, topLeft = Offset(w * 0.20f, h * 0.46f), size = androidx.compose.ui.geometry.Size(w * 0.60f, h * 0.46f))
    drawCircle(color = ink, radius = w * 0.055f, center = Offset(w * 0.35f, h * 0.55f))
    drawCircle(color = ink, radius = w * 0.055f, center = Offset(w * 0.65f, h * 0.55f))
    drawOval(color = Color(0xFFE8CBAE), topLeft = Offset(w * 0.34f, h * 0.68f), size = androidx.compose.ui.geometry.Size(w * 0.32f, h * 0.18f))
    drawCircle(color = ink, radius = w * 0.025f, center = Offset(w * 0.44f, h * 0.77f))
    drawCircle(color = ink, radius = w * 0.025f, center = Offset(w * 0.56f, h * 0.77f))
}

private fun DrawScope.drawCat() {
    val w = size.width; val h = size.height
    val c = Color(0xFF4A3FCF)
    val belly = Color(0xFFF3F0FF)
    val ink = Color(0xFF1C1B2E)
    drawPath(Path().apply {
        moveTo(w * 0.16f, h * 0.30f); lineTo(w * 0.10f, h * 0.06f); lineTo(w * 0.34f, h * 0.24f); close()
    }, color = c)
    drawPath(Path().apply {
        moveTo(w * 0.84f, h * 0.30f); lineTo(w * 0.90f, h * 0.06f); lineTo(w * 0.66f, h * 0.24f); close()
    }, color = c)
    drawOval(color = c, topLeft = Offset(w * 0.12f, h * 0.20f), size = androidx.compose.ui.geometry.Size(w * 0.76f, h * 0.75f))
    drawOval(color = belly, topLeft = Offset(w * 0.30f, h * 0.48f), size = androidx.compose.ui.geometry.Size(w * 0.40f, h * 0.42f))
    drawCircle(color = ink, radius = w * 0.048f, center = Offset(w * 0.37f, h * 0.50f))
    drawCircle(color = ink, radius = w * 0.048f, center = Offset(w * 0.63f, h * 0.50f))
    drawPath(Path().apply {
        moveTo(w * 0.5f, h * 0.57f); lineTo(w * 0.46f, h * 0.62f); lineTo(w * 0.54f, h * 0.62f); close()
    }, color = ink)
    // Whiskers
    val whiskerColor = Color(0xFF1C1B2E).copy(alpha = 0.5f)
    drawLine(whiskerColor, Offset(w * 0.22f, h * 0.58f), Offset(w * 0.02f, h * 0.55f), strokeWidth = w * 0.012f)
    drawLine(whiskerColor, Offset(w * 0.22f, h * 0.63f), Offset(w * 0.02f, h * 0.65f), strokeWidth = w * 0.012f)
    drawLine(whiskerColor, Offset(w * 0.78f, h * 0.58f), Offset(w * 0.98f, h * 0.55f), strokeWidth = w * 0.012f)
    drawLine(whiskerColor, Offset(w * 0.78f, h * 0.63f), Offset(w * 0.98f, h * 0.65f), strokeWidth = w * 0.012f)
}
