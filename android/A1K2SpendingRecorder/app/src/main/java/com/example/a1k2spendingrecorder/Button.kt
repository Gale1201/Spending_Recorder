package com.example.a1k2spendingrecorder

import android.annotation.SuppressLint
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.res.painterResource

@Composable
fun Button(
    iconId: Int,
    promptText: String,
    height: Int = 30,
    outerPad: Int = 0,
    innerPad: Int = 3,
    cornerSize: Int = 16,
    outerColor: Color = Color(255,255,255),
    outerBorderWidth: Int = 3,
    outerBorderGradient: List<Color> = listOf<Color>(
            Color(255,255,255),
            Color(0,0,0)
            )
) {
    Box(
        modifier = Modifier
            .height(height.dp)
            .background(outerColor, shape = RoundedCornerShape(cornerSize.dp))
            .padding(outerPad.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(cornerSize.dp))
            .border(
                width = outerBorderWidth.dp,
                brush = Brush.linearGradient(outerBorderGradient),
                shape = RoundedCornerShape(cornerSize.dp)
            )
    ) {
        Row(
            modifier = Modifier
                .padding(innerPad.dp)
                .fillMaxSize()
        ) {
            Image(
                ImageBitmap.imageResource(iconId),
                null,
                filterQuality = FilterQuality.None,
                modifier = Modifier.height(48.dp).width(48.dp)
            )
            Spacer(modifier = Modifier.weight(1f))
            Text(
                promptText,
                modifier = Modifier.padding(vertical = 10.dp, horizontal = 20.dp),
                autoSize = TextAutoSize.StepBased(
                    minFontSize = 12.sp,
                    maxFontSize = 20.sp,
                )
            )
        }
    }
}