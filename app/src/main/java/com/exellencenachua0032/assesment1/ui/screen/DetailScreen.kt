package com.exellencenachua0032.assesment1.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.exellencenachua0032.assesment1.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    navController: NavController,
    nama: String
) {

    // dynamic deskripsi berdasarkan nama wisata
    val deskripsi = when(nama){

        "Pantai Pangandaran" ->
            stringResource(R.string.deskripsi_pantai)

        "Gunung Bromo" ->
            stringResource(R.string.deskripsi_gunung)
        "Danau Toba" ->
            stringResource(R.string.deskripsi_toba)

        else ->
            "Deskripsi tidak tersedia"
    }


    Scaffold(
        topBar = {

            TopAppBar(
                title = {
                    Text(nama)
                },

                navigationIcon = {
                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {

                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "kembali"
                        )
                    }
                }
            )

        }
    ) { paddingValues ->

        DetailContent(
            nama = nama,
            deskripsi = deskripsi,
            modifier = Modifier.padding(paddingValues)
        )

    }

}

@Composable
fun DetailContent(
    nama: String,
    deskripsi: String,
    modifier: Modifier = Modifier
) {

    // gambar dynamic juga
    val gambar = when(nama){

        "Pantai Pangandaran" -> R.drawable.pantai1
        "Gunung Bromo" -> R.drawable.bromo3
        "Danau Toba" -> R.drawable.toba2

        else -> R.drawable.pantai1
    }


    Column(
        modifier = modifier.padding(16.dp)
    ) {

        Image(
            painter = painterResource(gambar),
            contentDescription = "gambar wisata",

            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = nama,
            style = MaterialTheme.typography.titleLarge
        )

        Text(
            text = deskripsi,
            modifier = Modifier.padding(top = 8.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

    }

}