package io.github.lazyfu.gallery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.lazyfu.gallery.ui.theme.GalleryTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GalleryTheme {
                GalleryCard()
            }
        }
    }
}

data class Photo(
    val photoResID: Int,
    val titleResID: Int
)

@Composable
fun GalleryCard(modifier: Modifier = Modifier) {
    val gallery = mutableListOf(
        Photo(R.drawable.nikki, R.string.Nikki),
        Photo(R.drawable.doki, R.string.Doki),
        Photo(R.drawable.chikawa, R.string.Chiikawa)
    )
    var currentIndex by remember { mutableStateOf(0) }
    val currentPhoto = gallery[currentIndex]
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 40.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(currentPhoto.photoResID),
            contentScale = ContentScale.Fit,
            contentDescription = null,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = stringResource(currentPhoto.titleResID),
            fontSize = 30.sp,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .weight(0.1f),
        )
        Row(
            modifier = modifier
                .fillMaxWidth()
                .padding(top = 10.dp)
                .weight(0.2f),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(
                onClick = { if (currentIndex > 0) currentIndex-- },
                modifier = modifier,
                enabled = currentIndex > 0
            ) {
                Text(text = "Prev")
            }
            Button(
                onClick = { if (currentIndex < gallery.size - 1) currentIndex++ },
                modifier = modifier,
                enabled = currentIndex < gallery.size - 1
            ) {
                Text(text = "Next")
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    GalleryTheme {
        GalleryCard()
    }
}