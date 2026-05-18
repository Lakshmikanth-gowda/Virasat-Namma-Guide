package com.example.virasatnammaguide.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.virasatnammaguide.R

data class Place(
    val title: String,
    val image: Int
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onHampiClick: () -> Unit
) {

    var searchText by remember {
        mutableStateOf("")
    }

    val allPlaces = listOf(

        Place("Stone Chariot, Hampi", R.drawable.hampi),
        Place("Mysore Palace", R.drawable.mysore)
    )

    val places = allPlaces.filter {

        it.title.contains(
            searchText,
            ignoreCase = true
        )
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
            .padding(16.dp)
    ) {

        TopAppBar(

            title = {

                Text(
                    text = "Virasat-Namma Guide",

                    color = Color(0xFF111111),

                    fontSize = 24.sp,

                    fontWeight = FontWeight.Bold
                )
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            shape = RoundedCornerShape(24.dp),

            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFFFE9C9)
            )
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "Discover Karnataka Heritage",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Explore • Learn • Preserve",
                    color = Color.Black
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(

            value = searchText,

            onValueChange = {

                searchText = it
            },

            modifier = Modifier.fillMaxWidth(),

            placeholder = {

                Text(
                    "Search Heritage Places...",
                    color = Color.DarkGray
                )
            },

            leadingIcon = {
                Icon(Icons.Default.Search, null)
            },

            singleLine = true,

            shape = RoundedCornerShape(20.dp),

            colors = OutlinedTextFieldDefaults.colors(

                focusedBorderColor = Color(0xFF0B5D3B),

                unfocusedBorderColor = Color.Gray,

                cursorColor = Color.Black,

                focusedTextColor = Color.Black,

                unfocusedTextColor = Color.Black
            )
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Popular Heritage Places",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyRow {

            items(places) { place ->

                Card(

                    modifier = Modifier
                        .width(240.dp)
                        .padding(end = 14.dp)
                        .clickable {

                            if (place.title.contains("Hampi")) {

                                onHampiClick()
                            }
                        },

                    shape = RoundedCornerShape(20.dp)
                ) {

                    Box {

                        Image(
                            painter = painterResource(place.image),
                            contentDescription = null,

                            modifier = Modifier
                                .fillMaxWidth()
                                .height(180.dp),

                            contentScale = ContentScale.Crop
                        )

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .align(Alignment.BottomStart)
                                .background(

                                    Brush.verticalGradient(

                                        colors = listOf(
                                            Color.Transparent,
                                            Color.Black.copy(alpha = 0.75f)
                                        )
                                    )
                                )
                        ) {

                            Column(
                                modifier = Modifier.padding(16.dp)
                            ) {

                                Text(
                                    text = place.title,

                                    color = Color.White,

                                    fontSize = 18.sp,

                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(modifier = Modifier.height(4.dp))

                                Text(
                                    text =
                                        if (place.title.contains("Hampi"))
                                            "UNESCO Heritage Site"
                                        else
                                            "Royal Karnataka Landmark",

                                    color = Color.LightGray,

                                    fontSize = 13.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}