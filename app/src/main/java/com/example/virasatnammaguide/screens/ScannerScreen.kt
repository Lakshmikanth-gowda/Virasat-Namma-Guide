package com.example.virasatnammaguide.screens

import android.app.Activity
import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.zxing.integration.android.IntentIntegrator

@Composable
fun ScannerScreen() {

    val context = LocalContext.current
    val activity = context as Activity

    val launcher =
        rememberLauncherForActivityResult(

            contract =
                ActivityResultContracts.StartActivityForResult()

        ) {

        }

    val infiniteTransition = rememberInfiniteTransition()

    val scanLineAlpha =
        infiniteTransition.animateFloat(

            initialValue = 0.2f,
            targetValue = 1f,

            animationSpec = infiniteRepeatable(

                animation = tween(
                    durationMillis = 1000,
                    easing = LinearEasing
                ),

                repeatMode = RepeatMode.Reverse
            )
        )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(

                    colors = listOf(
                        Color(0xFF061A12),
                        Color(0xFF0B5D3B)
                    )
                )
            ),

        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Heritage QR Scanner",

                color = Color.White,

                fontSize = 28.sp
            )

            Spacer(modifier = Modifier.height(30.dp))

            Box(
                modifier = Modifier
                    .size(260.dp)
                    .border(
                        width = 4.dp,
                        color = Color.White,
                        shape = RoundedCornerShape(24.dp)
                    ),

                contentAlignment = Alignment.Center
            ) {

                Icon(
                    Icons.Default.QrCodeScanner,
                    contentDescription = null,

                    tint = Color.White,

                    modifier = Modifier.size(120.dp)
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                        .padding(horizontal = 20.dp)
                        .alpha(scanLineAlpha.value)
                        .background(Color.Green)
                        .align(Alignment.Center)
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            Text(
                text = "Scan QR at Heritage Sites",

                color = Color.White,

                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Get audio guides instantly",

                color = Color.LightGray,

                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(40.dp))

            Button(

                onClick = {

                    val integrator =
                        IntentIntegrator(activity)

                    integrator.setDesiredBarcodeFormats(
                        IntentIntegrator.QR_CODE
                    )

                    integrator.setPrompt("Scan Heritage QR")

                    integrator.setBeepEnabled(true)

                    integrator.setOrientationLocked(true)

                    integrator.initiateScan()
                },

                shape = RoundedCornerShape(20.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White
                ),

                modifier = Modifier
                    .height(55.dp)
                    .width(200.dp)
            ) {

                Text(
                    text = "Start Scanning",

                    color = Color(0xFF0B5D3B),

                    fontSize = 18.sp
                )
            }
        }
    }
}