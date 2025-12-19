package com.example.campus360.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.campus360.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutCampusScreen(
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("About Campus") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_back),
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {

            // HEADER IMAGE
            Image(
                painter = painterResource(id = R.drawable.campus_main_map), // replace with campus image
                contentDescription = "Campus Image",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(20.dp))

            // TEXT CONTENT
            Column(
                modifier = Modifier
                    .padding(horizontal = 20.dp),
                horizontalAlignment = Alignment.Start
            ) {

                Text(
                    text = "Welcome to BTH Campus",
                    fontSize = 22.sp,
                    style = MaterialTheme.typography.headlineSmall
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Blekinge Institute of Technology (BTH) is known for its modern campus, "
                            + "innovative facilities, and beautiful seaside views. With world-class labs, "
                            + "lecture halls, collaborative study spaces, and a vibrant student life, "
                            + "the campus provides the perfect environment for learning, growth, and innovation.\n\n"
                            + "Explore buildings, navigate classrooms, and discover spaces designed "
                            + "to support your academic journey.",
                    fontSize = 16.sp,
                    lineHeight = 22.sp
                )

                Spacer(modifier = Modifier.height(30.dp))
            }
        }
    }
}
