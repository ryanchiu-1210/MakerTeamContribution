package app.contribution

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import app.contribution.ui.theme.ContributionSysTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ContributionSysTheme {
                Greeting()
            }
        }
    }
}

@Composable
fun Greeting() {
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    Scaffold(Modifier.fillMaxSize()) { innerPadding->
        Column(Modifier.fillMaxSize().padding(15.dp).padding(innerPadding)){
            
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ContributionSysTheme {
        Greeting()
    }
}