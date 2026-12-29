package com.luneta.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.luneta.app.ui.theme.LunexiaPurple
import com.luneta.app.ui.theme.LunexiaRed
import com.luneta.app.ui.theme.LunexiaText

@Composable
fun CinematicBanner(
    onExplore: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(300.dp)
            .clip(RoundedCornerShape(28.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        Color(0xFF170D25),
                        Color(0xFF35114C),
                        Color(0xFF3B101D),
                    ),
                ),
            ),
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(LunexiaPurple.copy(alpha = 0.48f), Color.Transparent),
                    center = Offset(size.width * 0.9f, size.height * 0.25f),
                    radius = size.width * 0.62f,
                ),
                radius = size.width * 0.62f,
                center = Offset(size.width * 0.9f, size.height * 0.25f),
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(LunexiaRed.copy(alpha = 0.28f), Color.Transparent),
                    center = Offset(size.width * 0.84f, size.height * 0.92f),
                    radius = size.width * 0.45f,
                ),
                radius = size.width * 0.45f,
                center = Offset(size.width * 0.84f, size.height * 0.92f),
            )
        }
        Column(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .padding(horizontal = 28.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Text(
                text = "LUNEXIA",
                color = LunexiaPurple,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 3.sp,
            )
            Text(
                text = "Um universo\nà sua espera.",
                color = LunexiaText,
                fontSize = 32.sp,
                lineHeight = 37.sp,
                fontWeight = FontWeight.ExtraBold,
            )
            Text(
                text = "Descubra histórias no seu ritmo.",
                color = LunexiaText.copy(alpha = 0.78f),
                fontSize = 14.sp,
            )
            Button(
                onClick = onExplore,
                colors = ButtonDefaults.buttonColors(
                    containerColor = LunexiaRed,
                    contentColor = Color.White,
                ),
            ) {
                Text("Explorar catálogo", fontWeight = FontWeight.SemiBold)
            }
        }
    }
}
