package app.contribution

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.contribution.ui.theme.ContributionSysTheme
import kotlinx.serialization.internal.throwMissingFieldException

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
    var usernameText by remember{ mutableStateOf("")}
    var passwordText by remember { mutableStateOf("") }
    var isShowing by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().background(Color.White), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally){
        Image(painterResource(R.drawable.makerteam),"",Modifier.size(250.dp))
        Spacer(Modifier.padding(10.dp))
        Column(Modifier.fillMaxWidth(0.8f)) {
            Text("帳號", fontSize = 20.sp,color = Color.Black )
            OutlinedTextField(usernameText,{usernameText =it},Modifier.fillMaxWidth(), singleLine = true, textStyle = TextStyle(fontSize = 15.sp, color = Color.Black))
        }
        Spacer(Modifier.padding(10.dp))
        Column (Modifier.fillMaxWidth(0.8f)){
            Text("密碼", fontSize = 20.sp,color = Color.Black)
            if(isShowing){
                OutlinedTextField(passwordText,{passwordText =it},
                    Modifier.fillMaxWidth(),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    textStyle = TextStyle(fontSize = 15.sp, color = Color.Black),
                )
            }else{
                OutlinedTextField(passwordText,{passwordText =it},
                    Modifier.fillMaxWidth(),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    visualTransformation = PasswordVisualTransformation(),
                    textStyle = TextStyle(fontSize = 15.sp,color =Color.Black),

                )
            }
        }
        Spacer(Modifier.padding(10.dp))
        Button({}) { Text("登入", fontSize = 13.sp) }
        Spacer(Modifier.padding(10.dp))
        Button({}) { Text("註冊", fontSize = 13.sp)}
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ContributionSysTheme {
        Greeting()
    }
}