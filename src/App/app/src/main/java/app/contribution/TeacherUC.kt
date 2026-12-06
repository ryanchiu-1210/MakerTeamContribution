package app.contribution

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import app.contribution.ui.theme.ContributionSysTheme

class TeacherUC : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ContributionSysTheme {
                Greeting3()
            }
        }
    }
}

@Composable
fun Greeting3() {
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    Scaffol(){  }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview3() {
    ContributionSysTheme {
        Greeting3()
    }
}