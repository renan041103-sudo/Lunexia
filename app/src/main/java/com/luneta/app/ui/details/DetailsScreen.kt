package com.luneta.app.ui.details

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Surface
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.luneta.app.domain.CatalogItem
import com.luneta.app.ui.components.CatalogArtwork
import com.luneta.app.ui.theme.LunexiaBackground
import com.luneta.app.ui.theme.LunexiaMuted
import com.luneta.app.ui.theme.LunexiaPurple
import com.luneta.app.ui.theme.LunexiaSurface
import com.luneta.app.ui.theme.LunexiaText

@Composable
@OptIn(ExperimentalLayoutApi::class)
fun DetailsScreen(
    item: CatalogItem,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(LunexiaBackground),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
                .background(
                    Brush.verticalGradient(
                        listOf(LunexiaPurple.copy(alpha = 0.28f), LunexiaBackground),
                    ),
                ),
        ) {
            CatalogArtwork(
                imageUrl = item.featuredImageUrl,
                contentDescription = "Imagem de destaque de ${item.title}",
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = 26.dp)
                    .clip(RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)),
                height = 234.dp,
            )
            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(16.dp)
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(LunexiaBackground.copy(alpha = 0.78f)),
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Voltar",
                    tint = LunexiaText,
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(18.dp),
            verticalAlignment = Alignment.Bottom,
        ) {
            CatalogArtwork(
                imageUrl = item.posterUrl,
                contentDescription = "Cartaz de ${item.title}",
                modifier = Modifier
                    .size(width = 112.dp, height = 164.dp)
                    .clip(RoundedCornerShape(14.dp)),
                height = 164.dp,
            )
            Column(
                modifier = Modifier.padding(bottom = 6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    text = item.title,
                    color = LunexiaText,
                    fontSize = 25.sp,
                    lineHeight = 30.sp,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    text = item.category.title,
                    color = LunexiaPurple,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                )
            }
        }

        FlowRow(
            modifier = Modifier.padding(start = 24.dp, end = 24.dp, top = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            listOfNotNull(
                item.releaseYear?.toString(),
                item.ageRating,
                item.duration,
            ).forEach { detail ->
                MetadataChip(detail)
            }
            item.genres.forEach { genre ->
                MetadataChip(genre)
            }
        }

        Column(
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 22.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(
                text = "Sinopse",
                color = LunexiaText,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
            )
            Text(
                text = item.synopsis.ifBlank { "Sinopse não disponível." },
                color = LunexiaMuted,
                fontSize = 15.sp,
                lineHeight = 23.sp,
            )
            item.additionalDescription?.takeIf(String::isNotBlank)?.let { description ->
                Spacer(Modifier.height(6.dp))
                Text(
                    text = description,
                    color = LunexiaMuted,
                    fontSize = 14.sp,
                    lineHeight = 21.sp,
                )
            }
        }
    }
}

@Composable
private fun MetadataChip(label: String) {
    Surface(
        shape = RoundedCornerShape(50),
        color = LunexiaSurface,
    ) {
        Text(
            text = label,
            color = LunexiaText,
            fontSize = 12.sp,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
        )
    }
}
