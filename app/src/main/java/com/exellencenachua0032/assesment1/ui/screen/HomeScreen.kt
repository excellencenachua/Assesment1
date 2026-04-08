package com.exellencenachua0032.assesment1.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.exellencenachua0032.assesment1.model.Wisata
import com.exellencenachua0032.assesment1.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Wisata Indonesia")
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { paddingValues ->

        // panggil composable content
        HomeContent(
            navController = navController,
            modifier = Modifier.padding(paddingValues)
        )

    }
}

@Composable
fun HomeContent(
    navController: NavController,
    modifier: Modifier = Modifier
) {

    var search by rememberSaveable { mutableStateOf("") }

    val listWisata = listOf(
        Wisata(
            "Pantai Pangandaran",
            "Pangandaran",
            "Pantai terkenal di Jawa Barat",
            R.drawable.pantai1
        ),
        Wisata(
            "Gunung Bromo",
            "Jawa Timur",
            "Gunung dengan pemandangan indah",
            R.drawable.bromo3
        ),
        Wisata(
            "Danau Toba",
            "Sumatera Utara",
            "Danau terbesar di Indonesia",
            R.drawable.toba2
        )
    )

    val filtered = listWisata.filter {
        it.nama.contains(search, ignoreCase = true)
    }

    Column(
        modifier = modifier.padding(16.dp)
    ) {

        Text(
            text = "Daftar Wisata",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = search,
            onValueChange = { search = it },
            label = { Text("Cari Wisata") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn {

            items(filtered) { wisata ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                        .clickable {
                            navController.navigate("detail/${wisata.nama}")
                        }
                ) {

                    Column {

                        Image(
                            painter = painterResource(wisata.image),
                            contentDescription = wisata.nama,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(180.dp)
                        )

                        Text(
                            wisata.nama,
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier.padding(8.dp)
                        )

                        Text(
                            wisata.lokasi,
                            modifier = Modifier.padding(
                                start = 8.dp,
                                bottom = 8.dp
                            )
                        )
                    }
                }
            }
        }
    }
}