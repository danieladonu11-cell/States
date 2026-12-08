package com.cursokotlin.bottomnavigationdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.ui.tooling.preview.Preview
import com.cursokotlin.bottomnavigationdemo.ui.theme.BottomNavigationDemoTheme
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            BottomNavigationDemoTheme {
                MainScreen()
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun MainPreview() {
    MainScreen()
}