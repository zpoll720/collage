package com.example.collage

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.collage.ui.theme.CollageTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CollageTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CollagePortrait(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

//fun CollageHomeScreen (modifier: Modifier = Modifier, collageViewModel: CollageViewModel = viewModel()) {
//    if(LocalConfiguration.current.orientation == Configuration.ORIENTATION_PORTRAIT) {
//        CollagePortrait(modifier, collageViewModel)
//    } else {
//        CollageLandscape(modifier, collageViewModel)
//    }
//}

@Composable
fun CollagePortrait(modifier: Modifier = Modifier) {
    var imageSize by remember { mutableIntStateOf(120) }

    LazyColumn (

    ) {
        item {
            Image(
                painterResource(id = R.drawable.strawberry),
                contentDescription = "Slot Machine Wheel A",
                modifier = modifier.size(imageSize.dp)
            )
            Image(
                painterResource(id = R.drawable.cherry),
                contentDescription = "Slot Machine Wheel A",
                modifier = modifier.size(imageSize.dp)
            )
            Image(
                painterResource(id = R.drawable.pear),
                contentDescription = "Slot Machine Wheel A",
                modifier = modifier.size(imageSize.dp)
            )
            Image(
                painterResource(id = R.drawable.strawberry),
                contentDescription = "Slot Machine Wheel A",
                modifier = modifier.size(imageSize.dp)
            )
            Image(
                painterResource(id = R.drawable.strawberry),
                contentDescription = "Slot Machine Wheel A",
                modifier = modifier.size(imageSize.dp)
            )
            Image(
                painterResource(id = R.drawable.blueberry),
                contentDescription = "Slot Machine Wheel A",
                modifier = modifier.size(imageSize.dp)
            )
            Image(
                painterResource(id = R.drawable.strawberry),
                contentDescription = "Slot Machine Wheel A",
                modifier = modifier.size(imageSize.dp)
            )
            Image(
                painterResource(id = R.drawable.pear),
                contentDescription = "Slot Machine Wheel A",
                modifier = modifier.size(imageSize.dp)
            )

        }
//        items(20) { index →
//            Button(
//                onClick = {
//
//                }
//            ) {
//                Text("Button")
//            }
//        }
    }

}

@Composable
fun CollageLandscape(modifier: Modifier = Modifier, collageViewModel: CollageViewModel) {
    var imageSize by remember { mutableIntStateOf(120) }

    LazyRow (

    ) {
        item {
            Image(
                painterResource(id = R.drawable.strawberry),
                contentDescription = "Slot Machine Wheel A",
                modifier = modifier.size(imageSize.dp)
            )
            Image(
                painterResource(id = R.drawable.cherry),
                contentDescription = "Slot Machine Wheel A",
                modifier = modifier.size(imageSize.dp)
            )
            Image(
                painterResource(id = R.drawable.pear),
                contentDescription = "Slot Machine Wheel A",
                modifier = modifier.size(imageSize.dp)
            )
            Image(
                painterResource(id = R.drawable.strawberry),
                contentDescription = "Slot Machine Wheel A",
                modifier = modifier.size(imageSize.dp)
            )
            Image(
                painterResource(id = R.drawable.strawberry),
                contentDescription = "Slot Machine Wheel A",
                modifier = modifier.size(imageSize.dp)
            )
            Image(
                painterResource(id = R.drawable.blueberry),
                contentDescription = "Slot Machine Wheel A",
                modifier = modifier.size(imageSize.dp)
            )
            Image(
                painterResource(id = R.drawable.strawberry),
                contentDescription = "Slot Machine Wheel A",
                modifier = modifier.size(imageSize.dp)
            )
            Image(
                painterResource(id = R.drawable.pear),
                contentDescription = "Slot Machine Wheel A",
                modifier = modifier.size(imageSize.dp)
            )
        }
    }
}
