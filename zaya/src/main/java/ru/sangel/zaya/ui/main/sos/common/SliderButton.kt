package ru.sangel.zaya.ui.main.sos.common

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateIntOffsetAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.rememberSplineBasedDecay
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.AnchoredDraggableState
import androidx.compose.foundation.gestures.DraggableAnchors
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.anchoredDraggable
import androidx.compose.foundation.gestures.animateTo
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import ru.sangel.common.ui.theme.SangelTheme
import ru.sangel.zaya.R
import ru.sangel.zaya.presentation.entities.SosState
import kotlin.math.roundToInt

private enum class AnchorState { Start, End }

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun SliderButton(
    sosState: SosState,
    modifier: Modifier = Modifier,
    onSlideToEnd: () -> Unit = {},
    onCancelClicked: () -> Unit = {}
) {
    val density = LocalDensity.current
    val hapticFeedback = LocalHapticFeedback.current
    var fullWidth by remember { mutableIntStateOf(SliderSpecs.MAX_FULL_WIDTH) }

    val startOfTrackPx = 0f
    val endOfTrackPx = remember(fullWidth) {
        with(density) { fullWidth - (SliderSpecs.Track.padding * 2 + SliderSpecs.Thumb.size).toPx() }
    }

    val snapThreshold = SliderSpecs.SNAP_THRESHOLD
    val decaySpec = rememberSplineBasedDecay<Float>()
    val draggableState = remember {
        AnchoredDraggableState(
            initialValue = sosState.getCurrentAnchorState(),
            anchors = DraggableAnchors {
                AnchorState.Start at startOfTrackPx
                AnchorState.End at endOfTrackPx
            },
            positionalThreshold = { totalDistance ->
                snapThreshold * totalDistance
            },
            velocityThreshold = {
                with(density) { SliderSpecs.velocityThreshold.toPx() }
            },
            snapAnimationSpec = tween(),
            decayAnimationSpec = decaySpec
        )
    }

    LaunchedEffect(key1 = sosState) {
        draggableState.animateTo(sosState.getCurrentAnchorState())
    }
    Track(
        sosState = sosState,
        modifier = modifier,
        onCancelClicked = onCancelClicked,
        onSizeChanged = {
            fullWidth = it.width
            draggableState.updateAnchors(
                DraggableAnchors {
                    AnchorState.Start at startOfTrackPx
                    AnchorState.End at endOfTrackPx
                }
            )
        }) {
        val hintOffset = animateIntOffsetAsState(
            targetValue = sosState.getHintOffset(density),
            label = SliderSpecs.Hint.OFFSET_ANIMATION_LABEL
        )
        Hint(sosState = sosState, modifier = Modifier
            .offset { hintOffset.value }
            .align(Alignment.CenterStart))
        Thumb(
            timer = sosState.getTime(),
            modifier = Modifier
                .offset {
                    IntOffset(draggableState.offset.roundToInt(), 0)
                }
                .anchoredDraggable(
                    enabled = sosState is SosState.Idle,
                    state = draggableState,
                    orientation = Orientation.Horizontal,
                )
        )
    }

    LaunchedEffect(key1 = draggableState.targetValue) {
        if (draggableState.targetValue == AnchorState.End) {
            hapticFeedback.performHapticFeedback(HapticFeedbackType.LongPress)
            onSlideToEnd()
        }
    }
}

@Composable
fun Track(
    sosState: SosState,
    modifier: Modifier = Modifier,
    onCancelClicked: () -> Unit,
    onSizeChanged: (IntSize) -> Unit,
    content: @Composable (BoxScope.() -> Unit)
) {
    val animateColorAsState by animateColorAsState(
        targetValue = when (sosState) {
            is SosState.CancelWait -> MaterialTheme.colorScheme.error
            is SosState.FindSavers, is SosState.SaversFounded -> MaterialTheme.colorScheme.outline
            SosState.Idle -> MaterialTheme.colorScheme.background
        },
        label = SliderSpecs.Track.COLOR_ANIMATION_LABEL
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .onSizeChanged(onSizeChanged)
            .background(
                color = animateColorAsState,
                shape = RoundedCornerShape(SliderSpecs.Track.cornerRadius)
            )
            .borderIf { sosState is SosState.Idle }
            .clickable(
                interactionSource = null,
                indication = null,
                enabled = sosState is SosState.CancelWait,
                onClick = onCancelClicked
            )
            .padding(SliderSpecs.Track.padding),
        content = content
    )
}

@Composable
fun Hint(sosState: SosState, modifier: Modifier = Modifier) {
    val textResource = when (sosState) {
        is SosState.CancelWait -> R.string.cancel_call
        is SosState.FindSavers -> R.string.find_savers
        SosState.Idle -> R.string.call_savers
        is SosState.SaversFounded -> R.string.savers_founded
    }
    Text(
        text = stringResource(id = textResource),
        color = if (sosState is SosState.Idle) Color.Black else Color.White,
        style = MaterialTheme.typography.titleMedium,
        modifier = modifier,
    )
}

@Composable
fun Thumb(
    timer: String?,
    modifier: Modifier = Modifier
) {
    val background = if (timer == null) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onError
    Box(
        modifier = modifier
            .size(SliderSpecs.Thumb.size)
            .background(color = background, shape = CircleShape)
            .padding(SliderSpecs.Thumb.padding),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = timer ?: stringResource(id = R.string.sos),
            color = if (timer == null) MaterialTheme.colorScheme.onError else MaterialTheme.colorScheme.error,
            style = MaterialTheme.typography.titleMedium
        )
    }
}

private fun SosState.getCurrentAnchorState() =
    if (this is SosState.Idle) AnchorState.Start else AnchorState.End

private fun SosState.getHintOffset(density: Density): IntOffset {
    val size = with(density) {
        when (this@getHintOffset) {
            is SosState.CancelWait, is SosState.FindSavers, is SosState.SaversFounded -> SliderSpecs.Hint.offset.toPx()
            SosState.Idle -> (SliderSpecs.Hint.offset.toPx() + SliderSpecs.Thumb.size.toPx())
        }
    }

    return IntOffset(size.roundToInt(), 0)
}

@Composable
private fun Modifier.borderIf(predicate: () -> Boolean): Modifier {
    return if (predicate()) {
        border(
            width = SliderSpecs.Track.borderWidth,
            color = MaterialTheme.colorScheme.outline,
            shape = RoundedCornerShape(SliderSpecs.Track.cornerRadius)
        )
    } else this
}

@Preview
@Composable
private fun PreviewSliderButton() {
    SangelTheme {
        var sosState by remember {
            mutableStateOf<SosState>(SosState.Idle)
        }
        SliderButton(
            sosState = sosState,
            modifier = Modifier.width(320.dp),
            onSlideToEnd = { sosState = SosState.CancelWait(123) }
        ) {
            sosState = SosState.Idle
        }
    }
}

@Preview
@Composable
private fun PreviewSliderButtonStates() {
    SangelTheme {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            for (i in listOf(
                SosState.Idle,
                SosState.SaversFounded(123),
                SosState.FindSavers(123),
                SosState.CancelWait(123)
            )) {
                SliderButton(sosState = i) {}
            }
        }
    }
}
