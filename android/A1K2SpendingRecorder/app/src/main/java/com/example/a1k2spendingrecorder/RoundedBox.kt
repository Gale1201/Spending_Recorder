package com.example.a1k2spendingrecorder

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.res.painterResource

@Composable
fun RoundedBox(
    height: Int,
    cornerSize: Int = 16,
    borderWidth: Int = 2,
    borderColor: List<Color> = listOf(Color(255,255,255)),
    padding: Int = 12,
    alignment: Alignment = Alignment.Center,
    text: List<String> = listOf("",""),
    textAlignment: List<TextAlign> = listOf<TextAlign>(TextAlign.Start, TextAlign.Start),
    textColor: List<List<Int>> = listOf(listOf<Int>(255,255,255),listOf<Int>(255,255,255)),
    @SuppressLint("ModifierParameter") textModifier: List<Modifier> = listOf(Modifier, Modifier),
    autoSize: List<TextAutoSize> = listOf(TextAutoSize.StepBased(
        minFontSize = 12.sp,
        maxFontSize = 20.sp,
    ), TextAutoSize.StepBased(
        minFontSize = 24.sp,
        maxFontSize = 40.sp,
    )),
    ) {
    Box (
        modifier = Modifier
            .fillMaxWidth()
            .height(height.dp)
            .clip(RoundedCornerShape(cornerSize.dp))
            .border(
                width = borderWidth.dp,
                brush = Brush.linearGradient(colors = borderColor),
                shape = RoundedCornerShape(cornerSize.dp)
            )
            .padding(padding.dp),
        contentAlignment = alignment
    ) {
        Image(
            ImageBitmap.imageResource(R.drawable.budgetbg),
            null,
            filterQuality = FilterQuality.None,
            contentScale = ContentScale.Crop,
            modifier = Modifier.matchParentSize()
        )
        Column {
            Text(
                text[0],
                textAlign = textAlignment[0],
                autoSize = autoSize[0],
                color = Color(textColor[0][0], textColor[0][1], textColor[0][2]),
                modifier = textModifier[0]
            )
            Text(text[1],
                textAlign = textAlignment[1],
                autoSize = autoSize[1],
                color = Color(textColor[1][0],textColor[1][1],textColor[1][2]),
                modifier = textModifier[1]
            )
            BarProgress(
                120f,
                180f,
                40,
                12,
                12,
                2,
                listOf(
                    Color(255,255,255,170),
                    Color(0,0,0)
                )
            )
        }
    }
}