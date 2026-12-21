package com.example.a1k2spendingrecorder

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.times

@Composable
fun BarProgress(
    remainder: Float,
    budget: Float,
    barHeight: Int,
    barPadding: Int,
    barRounding: Int,
    borderWidth: Int,
    borderColor: List<Color>,
) {
    val ratio = remainder / budget
    Box(
        modifier = Modifier
            .height(barHeight.dp)
            .fillMaxWidth()
            .padding(barPadding.dp)
            .clip(RoundedCornerShape(barRounding.dp))
            .background(borderColor[0])
            .border(
                width = borderWidth.dp,
                brush = Brush.linearGradient(colors = borderColor),
                shape = RoundedCornerShape(barRounding.dp)
            )
    ) {
        Box(
            modifier = Modifier
                .background(Color(255,255,255))
                .height(barHeight.dp)
                .fillMaxWidth(ratio)

        )
    }
}