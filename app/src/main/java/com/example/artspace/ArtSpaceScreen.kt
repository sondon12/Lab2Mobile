package com.example.artspace

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun ArtSpaceScreen() {

    val artworks = ArtworkRepository.artworks

    var index by rememberSaveable { mutableIntStateOf(0) }

    val current = artworks[index]

    val isFirst = index == 0
    val isLast = index == artworks.lastIndex

    val configuration = LocalConfiguration.current
    val isLandscape =
        configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    if (isLandscape) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            ArtworkImage(current, Modifier.weight(1f))

            Spacer(Modifier.width(16.dp))

            ArtworkInfo(
                current,
                index,
                isFirst,
                isLast,
                onPrev = { index-- },
                onNext = { index++ },
                modifier = Modifier.weight(1f)
            )
        }
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly
        ) {

            ArtworkImage(current)

            ArtworkInfo(
                current,
                index,
                isFirst,
                isLast,
                onPrev = { index-- },
                onNext = { index++ }
            )
        }
    }
}

@Composable
fun ArtworkImage(art: Artwork, modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(art.imageRes),
        contentDescription = stringResource(art.contentDescRes),
        modifier = modifier
            .fillMaxWidth()
            .height(300.dp)
    )
}

@Composable
fun ArtworkInfo(
    art: Artwork,
    index: Int,
    isFirst: Boolean,
    isLast: Boolean,
    onPrev: () -> Unit,
    onNext: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = stringResource(art.titleRes),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "${stringResource(art.authorRes)} (${art.year})"
        )

        Spacer(Modifier.height(16.dp))

        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier.fillMaxWidth()
        ) {

            Button(
                onClick = onPrev,
                enabled = !isFirst
            ) {
                Text(stringResource(R.string.previous))
            }

            Button(
                onClick = onNext,
                enabled = !isLast
            ) {
                Text(stringResource(R.string.next))
            }
        }
    }
}