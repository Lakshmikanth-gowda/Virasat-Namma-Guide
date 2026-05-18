package com.example.virasatnammaguide.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.virasatnammaguide.ui.theme.DarkGreen

@Composable
fun MainScreen() {

    var selected by remember {
        mutableStateOf(0)
    }

    Scaffold(

        bottomBar = {

            NavigationBar(
                containerColor = DarkGreen
            ) {

                NavigationBarItem(
                    selected = selected == 0,
                    onClick = { selected = 0 },

                    icon = {
                        Icon(
                            Icons.Default.Home,
                            contentDescription = null
                        )
                    },

                    label = {
                        Text("Home")
                    },

                    colors = NavigationBarItemDefaults.colors(

                        selectedIconColor = Color.White,
                        selectedTextColor = Color.White,

                        unselectedIconColor = Color.LightGray,
                        unselectedTextColor = Color.LightGray,

                        indicatorColor = Color.Transparent
                    )
                )

                NavigationBarItem(
                    selected = selected == 1,
                    onClick = { selected = 1 },

                    icon = {
                        Icon(
                            Icons.Default.QrCodeScanner,
                            contentDescription = null
                        )
                    },

                    label = {
                        Text("Scan")
                    },

                    colors = NavigationBarItemDefaults.colors(

                        selectedIconColor = Color.White,
                        selectedTextColor = Color.White,

                        unselectedIconColor = Color.LightGray,
                        unselectedTextColor = Color.LightGray,

                        indicatorColor = Color.Transparent
                    )
                )

                NavigationBarItem(
                    selected = selected == 2,
                    onClick = { selected = 2 },

                    icon = {
                        Icon(
                            Icons.Default.Headphones,
                            contentDescription = null
                        )
                    },

                    label = {
                        Text("Audio")
                    },

                    colors = NavigationBarItemDefaults.colors(

                        selectedIconColor = Color.White,
                        selectedTextColor = Color.White,

                        unselectedIconColor = Color.LightGray,
                        unselectedTextColor = Color.LightGray,

                        indicatorColor = Color.Transparent
                    )
                )

                NavigationBarItem(
                    selected = selected == 3,
                    onClick = { selected = 3 },

                    icon = {
                        Icon(
                            Icons.Default.Person,
                            contentDescription = null
                        )
                    },

                    label = {
                        Text("Passport")
                    },

                    colors = NavigationBarItemDefaults.colors(

                        selectedIconColor = Color.White,
                        selectedTextColor = Color.White,

                        unselectedIconColor = Color.LightGray,
                        unselectedTextColor = Color.LightGray,

                        indicatorColor = Color.Transparent
                    )
                )
            }
        }

    ) { paddingValues ->

        Surface(
            modifier = Modifier.padding(paddingValues)
        ) {

            when (selected) {

                0 -> HomeScreen(

                    onHampiClick = {

                        selected = 2
                    }
                )

                1 -> ScannerScreen()

                2 -> AudioScreen()

                3 -> PassportScreen()
            }
        }
    }
}