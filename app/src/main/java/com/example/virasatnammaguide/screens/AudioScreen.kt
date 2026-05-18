package com.example.virasatnammaguide.screens

import android.media.MediaPlayer
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.virasatnammaguide.R

@Composable
fun AudioScreen() {

    val context = LocalContext.current

    var isKannada by remember {
        mutableStateOf(false)
    }

    val mediaPlayer = remember(isKannada) {

        MediaPlayer.create(

            context,

            if (isKannada)
                R.raw.hampi_kannada
            else
                R.raw.hampi_audio
        )
    }

    var isPlaying by remember {
        mutableStateOf(mediaPlayer.isPlaying)
    }

    LaunchedEffect(mediaPlayer) {

        mediaPlayer.start()

        isPlaying = true
    }

    DisposableEffect(mediaPlayer) {

        onDispose {

            if (mediaPlayer.isPlaying) {

                mediaPlayer.stop()
            }

            mediaPlayer.release()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFFF8E7),
                        Color.White
                    )
                )
            )
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            painter = painterResource(R.drawable.hampi),
            contentDescription = null,

            modifier = Modifier
                .fillMaxWidth()
                .height(280.dp),

            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Hampi Audio Guide",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Button(
                onClick = {

                    isKannada = false

                    Toast.makeText(
                        context,
                        "English Selected",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            ) {

                Text("English")
            }

            Button(
                onClick = {

                    isKannada = true

                    Toast.makeText(
                        context,
                        "Kannada Selected",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            ) {

                Text("ಕನ್ನಡ")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            shape = RoundedCornerShape(20.dp),

            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {

            Column(
                modifier = Modifier.padding(18.dp)
            ) {

                Text(
                    text = "About Hampi",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(

                    text =
                        if (isKannada)

                            "ಹಂಪಿ ವಿಜಯನಗರ ಸಾಮ್ರಾಜ್ಯದ ರಾಜಧಾನಿಯಾಗಿದ್ದು, ಕರ್ನಾಟಕದ ಅತ್ಯಂತ ಪ್ರಸಿದ್ಧ ಯುನೆಸ್ಕೋ ಪಾರಂಪರಿಕ ತಾಣಗಳಲ್ಲಿ ಒಂದಾಗಿದೆ."

                        else

                            "Hampi was the capital of the Vijayanagara Empire and is one of Karnataka's most famous UNESCO World Heritage Sites known for temples and stone architecture.",

                    fontSize = 17.sp,
                    color = Color.Black
                )
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        IconButton(

            onClick = {

                if (mediaPlayer.isPlaying) {

                    mediaPlayer.pause()

                    isPlaying = false

                    Toast.makeText(
                        context,
                        "Audio Paused",
                        Toast.LENGTH_SHORT
                    ).show()

                } else {

                    mediaPlayer.start()

                    isPlaying = true

                    Toast.makeText(
                        context,
                        "Playing Audio",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        ) {

            Icon(

                imageVector =
                    if (isPlaying)
                        Icons.Default.Pause
                    else
                        Icons.Default.PlayArrow,

                contentDescription = null,

                modifier = Modifier.size(90.dp),

                tint = Color(0xFF0B5D3B)
            )
        }
    }
}