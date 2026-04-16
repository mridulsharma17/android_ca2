package com.example.classwork
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.test.services.storage.file.PropertyFile
import androidx.compose.foundation.layout.Column

class ProfileActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        val name = intent.getStringExtra("name")
        val age = intent.getStringExtra("age")

        setContent {
            Column {
                Text("Patient Profile")
                Text("Name: $name")
                Text("Age: $age")
            }
        }
    }
}
