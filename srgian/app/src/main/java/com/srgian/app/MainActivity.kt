package com.srgian.app
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import com.srgian.app.ui.navigation.AppNavGraph
import com.srgian.app.ui.navigation.Screen
import com.srgian.app.ui.theme.SRGianTheme
import dagger.hilt.android.AndroidEntryPoint
import com.srgian.app.core.SessionManager
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    
    @Inject
    lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SRGianTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val isLoggedIn by sessionManager.isLoggedIn.collectAsState()
                    val navController = rememberNavController()

                    if (isLoggedIn) {
                        AppNavGraph(navController = navController, startDestination = Screen.MainFeed.route)
                    } else {
                        AppNavGraph(navController = navController, startDestination = Screen.Login.route)
                    }
                }
            }
        }
    }
}
