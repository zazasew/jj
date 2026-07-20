package com.morningdigest.app.ui.mascot

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import com.morningdigest.app.data.prefs.MascotCharacter
import kotlinx.coroutines.launch

/**
 * The assistant mascot: pops in with a character-specific entrance
 * animation and shows a speech bubble cycling through today's talking
 * points (tap the bubble to hear the next line). Dismiss with the X, or it
 * stays until dismissed - it doesn't auto-hide, since the whole point is
 * the user chose to summon it.
 */
@Composable
fun MascotOverlay(
    character: MascotCharacter,
    talkingPoints: List<String>,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    val offsetX = remember(character) { Animatable(entranceStartX(character)) }
    val offsetY = remember(character) { Animatable(entranceStartY(character)) }
    val scale = remember(character) { Animatable(entranceStartScale(character)) }
    val rotation = remember(character) { Animatable(0f) }
    val alpha = remember(character) { Animatable(0f) }
    var pointIndex by remember(character) { mutableIntStateOf(0) }

    LaunchedEffect(character) {
        launch { alpha.animateTo(1f, tween(180)) }
        when (character) {
            MascotCharacter.FOX -> {
                // Struts in from the side with a light springy bounce.
                offsetX.animateTo(0f, spring(dampingRatio = 0.45f, stiffness = 220f))
                rotation.animateTo(6f, tween(110))
                rotation.animateTo(-4f, tween(110))
                rotation.animateTo(0f, tween(110))
            }

            MascotCharacter.OWL -> {
                // Drops in from above and settles like it just landed on a perch.
                offsetY.animateTo(0f, spring(dampingRatio = 0.35f, stiffness = 260f))
                scale.animateTo(1.08f, tween(90))
                scale.animateTo(1f, tween(130))
            }

            MascotCharacter.PANDA -> {
                // Calm, steady walk-in with a couple of small footstep bobs.
                launch {
                    offsetY.animateTo(
                        0f,
                        keyframes {
                            durationMillis = 800
                            0f at 0
                            -8f at 200
                            0f at 400
                            -6f at 600
                            0f at 800
                        }
                    )
                }
                offsetX.animateTo(0f, tween(800, easing = LinearEasing))
            }

            MascotCharacter.RABBIT -> {
                // A few decreasing hops while hopping into place.
                launch {
                    offsetY.animateTo(
                        0f,
                        keyframes {
                            durationMillis = 900
                            0f at 0
                            -34f at 180
                            0f at 320
                            -18f at 480
                            0f at 600
                            -8f at 740
                            0f at 900
                        }
                    )
                }
                offsetX.animateTo(0f, tween(900, easing = FastOutSlowInEasing))
            }

            MascotCharacter.BULL -> {
                // A firm, confident march with one solid stomp on arrival.
                offsetX.animateTo(0f, spring(dampingRatio = 0.55f, stiffness = 180f))
                scale.animateTo(0.92f, tween(80))
                scale.animateTo(1f, tween(150))
            }

            MascotCharacter.CAT -> {
                // Jumps in and spins once before landing.
                launch { rotation.animateTo(360f, tween(480, easing = FastOutSlowInEasing)) }
                scale.animateTo(1.15f, tween(240))
                scale.animateTo(1f, tween(180))
            }
        }
    }

    Box(modifier, contentAlignment = Alignment.TopCenter) {
        Column(
            Modifier
                .graphicsLayer {
                    translationX = offsetX.value
                    translationY = offsetY.value
                    scaleX = scale.value
                    scaleY = scale.value
                    rotationZ = rotation.value
                    this.alpha = alpha.value
                }
                .padding(top = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Speech bubble
            Box(
                Modifier
                    .clip(RoundedCornerShape(18.dp))
                    .background(MaterialTheme.colorScheme.surfaceContainerHigh)
                    .clickable { pointIndex = (pointIndex + 1) % talkingPoints.size.coerceAtLeast(1) }
                    .padding(horizontal = 16.dp, vertical = 12.dp)
                    .width(260.dp)
            ) {
                Column {
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "${character.displayName} · ${character.role}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        IconButton(onClick = onDismiss, modifier = Modifier.size(18.dp)) {
                            Icon(Icons.Filled.Close, contentDescription = "Dismiss assistant", modifier = Modifier.size(14.dp))
                        }
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(
                        talkingPoints.getOrElse(pointIndex) { "" },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (talkingPoints.size > 1) {
                        Spacer(Modifier.height(6.dp))
                        Text(
                            "Tap for more (${pointIndex + 1}/${talkingPoints.size})",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            Spacer(Modifier.height(2.dp))
            MascotIllustration(character, modifier = Modifier.size(84.dp))
        }
    }
}

private fun entranceStartX(character: MascotCharacter): Float = when (character) {
    MascotCharacter.FOX, MascotCharacter.BULL -> 260f
    else -> 0f
}

private fun entranceStartY(character: MascotCharacter): Float = when (character) {
    MascotCharacter.OWL -> -220f
    MascotCharacter.PANDA -> 0f
    MascotCharacter.RABBIT -> 60f
    else -> 0f
}

private fun entranceStartScale(character: MascotCharacter): Float = when (character) {
    MascotCharacter.CAT -> 0f
    else -> 1f
}
