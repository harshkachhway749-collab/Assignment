package com.example.assignmenti

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.assignmenti.ui.HomeScreen
import com.example.assignmenti.ui.theme.AssignmentITheme
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.assignmenti.ui.FlashViewModal






class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val flashViewModalmain: FlashViewModal = viewModel()
            AssignmentITheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    //✅ 2. Call your API only once when the screen opens

                    HomeScreen(flashViewModal = flashViewModalmain,modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}



