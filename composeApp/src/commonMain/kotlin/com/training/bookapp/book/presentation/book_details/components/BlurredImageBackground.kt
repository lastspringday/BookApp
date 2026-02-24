package com.training.bookapp.book.presentation.book_details.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color.Companion.Red
import androidx.compose.ui.graphics.Color.Companion.Transparent
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import bookapp.composeapp.generated.resources.Res
import bookapp.composeapp.generated.resources.book_cover
import bookapp.composeapp.generated.resources.mark_as_favorite
import bookapp.composeapp.generated.resources.remove_from_favorites
import bookapp.composeapp.generated.resources.test
import coil3.compose.AsyncImagePainter
import coil3.compose.AsyncImagePainter.State.Empty.painter
import coil3.compose.rememberAsyncImagePainter
import com.training.bookapp.core.presentation.PulseAnimation
import com.training.bookapp.design_system.DarkBlue
import com.training.bookapp.design_system.DesertWhite
import com.training.bookapp.design_system.SandYellow
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun BlurredImageBackground(
    imageUrl: String?,
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    var imageLoadResult by remember {
        mutableStateOf<Result<Painter>?>(null)
    }
    val painter = rememberAsyncImagePainter(
        model = imageUrl,
        onSuccess = {
            val size = it.painter.intrinsicSize
            imageLoadResult = if(size.width > 1 && size.height > 1) {
                Result.success(it.painter)
            } else {
                Result.failure(Exception("Invalid image dimensions"))
            }
        },
        onError = {
            it.result.throwable.printStackTrace()
        })
    
    Box(modifier = modifier) {
        Column(modifier = modifier.fillMaxSize()) {
            Box(modifier = Modifier.weight(0.3f).fillMaxWidth().background(DarkBlue)) {
               Image(
                        painter = painter,
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .matchParentSize()
                            .blur(20.dp)
                    )
                }
            Box(modifier = Modifier.weight(0.7f).fillMaxWidth().background(DesertWhite))
        }
        
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Spacer(modifier = Modifier.fillMaxHeight(0.15f))
            Box(
                modifier = Modifier
                    .fillMaxHeight(0.3f)
                    .aspectRatio(2 / 3f)
                    .clip(
                        RoundedCornerShape(8.dp),
                    ),
                contentAlignment = Alignment.Center
            ) {
                AnimatedContent(imageLoadResult) { result ->
                    when (result) {
                        null -> PulseAnimation(
                            modifier = Modifier.size(60.dp)
                        )
                        else -> {
                            Image(
                                painter = if(result.isSuccess) painter else painterResource(Res.drawable.test),
                                contentDescription = stringResource(Res.string.book_cover),
                                contentScale = if(result.isSuccess) ContentScale.Crop else ContentScale.Inside,
                                modifier = Modifier
                                    .fillMaxSize(),
                            )
                        }
                    }
                }
                IconButton(
                    onClick = onFavoriteClick,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .background(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    SandYellow, Transparent
                                ),
                                radius = 70f
                            )
                        )
                ) {
                    Icon(
                        imageVector = if(isFavorite) {
                            Icons.Filled.Favorite
                        } else {
                            Icons.Outlined.FavoriteBorder
                        },
                        tint = Red,
                        contentDescription = if(isFavorite) {
                            stringResource(Res.string.remove_from_favorites)
                        } else {
                            stringResource(Res.string.mark_as_favorite)
                        }
                    )
                }
            }
            content()
        }
    }
    
    
}

@Composable
@Preview
fun BlurredImageBackgroundPreview() {
    BlurredImageBackground(
        imageUrl = "https://covers.openlibrary.org/b/olid/OL38795112M-L.jpg",
        isFavorite = true,
        onFavoriteClick = { },
        modifier = Modifier,
        content = { Text("Hello")}
    )
}