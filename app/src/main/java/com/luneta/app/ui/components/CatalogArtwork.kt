package com.luneta.app.ui.components

import android.graphics.BitmapFactory
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.produceState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Image
import com.luneta.app.ui.theme.LunexiaPurple
import com.luneta.app.ui.theme.LunexiaSurface
import com.luneta.app.ui.theme.LunexiaSurfaceElevated
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.IOException
import java.net.URL

@Composable
fun CatalogArtwork(
    imageUrl: String?,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    height: Dp,
) {
    val bitmap = produceState<android.graphics.Bitmap?>(initialValue = null, imageUrl) {
        value = if (imageUrl.isNullOrBlank()) {
            null
        } else {
            withContext(Dispatchers.IO) {
                try {
                    val url = URL(imageUrl)
                    if (url.protocol != "https" && url.protocol != "http") {
                        null
                    } else {
                        val connection = url.openConnection().apply {
                            connectTimeout = 5_000
                            readTimeout = 5_000
                        }
                        try {
                            connection.getInputStream().use { BitmapFactory.decodeStream(it) }
                        } finally {
                            (connection as? java.net.HttpURLConnection)?.disconnect()
                        }
                    }
                } catch (error: IOException) {
                    Log.w("CatalogArtwork", "Unable to load catalog artwork", error)
                    null
                }
            }
        }
    }

    Box(
        modifier = modifier
            .height(height)
            .clip(RoundedCornerShape(14.dp))
            .background(
                Brush.verticalGradient(
                    listOf(LunexiaSurfaceElevated, LunexiaSurface, LunexiaPurple.copy(alpha = 0.22f)),
                ),
            )
            .then(
                if (contentDescription != null) {
                    Modifier.semantics { this.contentDescription = contentDescription }
                } else {
                    Modifier
                },
            ),
        contentAlignment = Alignment.Center,
    ) {
        val loadedBitmap = bitmap.value
        if (loadedBitmap != null) {
            Image(
                bitmap = loadedBitmap.asImageBitmap(),
                contentDescription = contentDescription,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
            )
        } else {
            Text(
                text = "L",
                color = LunexiaPurple.copy(alpha = 0.72f),
                fontSize = 32.sp,
            )
        }
    }
}
