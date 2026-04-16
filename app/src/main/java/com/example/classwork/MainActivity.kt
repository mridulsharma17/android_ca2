package com.example.classwork

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.test.services.storage.file.PropertyFile

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DashboardScreen()
        }
    }
}

@Composable
fun DashboardScreen() {

    val context = LocalContext.current
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier= Modifier.fillMaxSize()
    ) {
        Text("menu")
        Button(onClick = {})
        {
            Text("appointment page")
        }
        Button(onClick = {})
        {
            Text("billing page")
        }
        Button(onClick = {

            // Intent creation
            val intent = Intent(context, ProfileActivity::class.java)

            // Passing data (Intent Extras)
            intent.putExtra("name", "Mridul")
            intent.putExtra("age", "21")

            context.startActivity(intent)

        }) {
            Text("Go to Profile")
        }
    }
}


