@file:OptIn(ExperimentalFoundationStyleApi::class)

package com.mmfsin.copixuelascompose.utils

import android.content.Context
import android.content.Intent
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.style.ExperimentalFoundationStyleApi
import androidx.compose.foundation.style.graphicsLayer
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.mmfsin.copixuelascompose.domain.models.CoinResult
import com.mmfsin.copixuelascompose.domain.models.CoinResult.CARA
import com.mmfsin.copixuelascompose.domain.models.CoinResult.CRUZ
import com.mmfsin.copixuelascompose.presentation.BedRockActivity
import kotlin.math.roundToInt

fun Context.openBedRockActivity(navGraph: String, strArgs: String? = null, boolArgs: Boolean? = null) {
    val intent = Intent(this, BedRockActivity::class.java)
    intent.putExtra(BEDROCK_NAV_GRAPH, navGraph)
    strArgs?.let { intent.putExtra(BEDROCK_STR_ARGS, strArgs) }
    boolArgs?.let { intent.putExtra(BEDROCK_BOOL_ARGS, boolArgs) }
    startActivity(intent)
}

@Composable
fun AnimateX(
    targetX: Float,
    duration: Int = 1000,
    onEnd: () -> Unit = {},
    content: @Composable () -> Unit
) {
    val animatedX by animateDpAsState(
        targetValue = targetX.dp,
        animationSpec = tween(duration),
        finishedListener = { onEnd() }
    )

    Box(modifier = Modifier.offset(x = animatedX)) { content() }
}

@Composable
fun AnimateY(
    targetY: Float,
    duration: Int = 1000,
    onEnd: () -> Unit = {},
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val animatedY by animateDpAsState(
        targetValue = targetY.dp,
        animationSpec = tween(duration),
        finishedListener = { onEnd() }
    )

    Box(modifier = modifier.offset(y = animatedY)) { content() }
}

@Composable
fun ShowAlpha(
    visibleTrigger: Boolean,
    modifier: Modifier = Modifier,
    duration: Int = 1000,
    onEnd: () -> Unit = {},
    content: @Composable () -> Unit
) {
    val alpha by animateFloatAsState(
        targetValue = if (visibleTrigger) 1f else 0f,
        animationSpec = tween(duration),
        finishedListener = { if (visibleTrigger) onEnd() }
    )

    Box(modifier = modifier.alpha(alpha)) { content() }
}

@Composable
fun Modifier.shakeItem(shake: Boolean): Modifier {
    val offsetX = remember { Animatable(0f) }
    LaunchedEffect(shake) {
        if (shake) {
            offsetX.animateTo(
                targetValue = 0f,
                animationSpec = keyframes {
                    durationMillis = 600
                    -50f at 50
                    50f at 100
                    -45f at 150
                    40f at 200
                    -30f at 250
                    30f at 300
                    -20f at 400
                    20f at 450
                    -10f at 500
                    10f at 550
                    0f at 600
                }
            )
        }
    }

    return this.offset {
        IntOffset(offsetX.value.roundToInt(), 0)
    }
}

@Composable
fun FlipCoin(
    trigger: Boolean,
    action: (CoinResult) -> Unit,
    content: @Composable () -> Unit
) {
    val rotationY = remember { Animatable(0f) }

    LaunchedEffect(trigger) {
        if (trigger) {
            val duration = (2000..3500).random()
            val startTime = System.currentTimeMillis()

            while (System.currentTimeMillis() - startTime < duration) {
                rotationY.animateTo(
                    targetValue = rotationY.value + 360f,
                    animationSpec = tween(
                        durationMillis = 250,
                        easing = LinearEasing
                    )
                )
            }

            val result = try {
                val time = System.currentTimeMillis().toString()
                val last = time.last().digitToInt()
                if (last in 0..4) CRUZ else CARA

            } catch (e: Exception) {
                val rand = (1..12).random()
                if (rand in 1..7) CRUZ else CARA
            }
            action(result)
        }
    }

    Box(
        modifier = Modifier.graphicsLayer {
            this.rotationY = rotationY.value
            cameraDistance = 12f * density
        }
    ) {
        content()
    }
}

@Composable
fun SpinTheBottle(
    trigger: Int,
    modifier: Modifier = Modifier,
    spins: Float,
    duration: Long,
    lastRotation: Float,
    onEnd: (Float) -> Unit,
    content: @Composable () -> Unit
) {
    val rotation = remember { Animatable(lastRotation) }

    LaunchedEffect(trigger) {
        if (trigger > 0) {
            rotation.snapTo(lastRotation)

            rotation.animateTo(
                targetValue = spins,
                animationSpec = tween(
                    durationMillis = duration.toInt(),
                    easing = FastOutSlowInEasing
                )
            )
            onEnd(spins)
        }
    }

    Box(
        modifier = modifier.graphicsLayer {
            rotationZ = rotation.value
        }
    ) {
        content()
    }
}