package app.contribution

import android.content.Intent
import android.os.Bundle
import android.text.LoginFilter.UsernameFilterGMail
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.contribution.ui.theme.ContributionSysTheme
import kotlinx.coroutines.launch
import org.json.JSONObject

class RegisterUC : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ContributionSysTheme {
                Greeting2()
            }
        }
    }
}

@Composable
fun Greeting2() {
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    var usernameText by remember { mutableStateOf("") }
    var passwordText by remember { mutableStateOf("") }
    var confirmText by remember { mutableStateOf("") }
    Column (Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally){
        Text("註冊帳號", fontSize = 30.sp)
        Spacer(Modifier.padding(15.dp))
        Column(Modifier.fillMaxWidth(0.8f)) {
            Text("使用者名稱", fontSize = 20.sp)
            OutlinedTextField(usernameText,{usernameText =it},Modifier.fillMaxWidth().height(49.dp), singleLine = true, textStyle = TextStyle(fontSize = 15.sp, color = Color.Black))
        }
        Spacer(Modifier.padding(5.dp))
        Column (Modifier.fillMaxWidth(0.8f)){
            Text("密碼", fontSize = 20.sp)
            OutlinedTextField(passwordText,{passwordText =it},
                Modifier.fillMaxWidth().height(49.dp),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                visualTransformation = PasswordVisualTransformation(),
                textStyle = TextStyle(fontSize = 15.sp,color =Color.Black),
                )
        }
        Spacer(Modifier.padding(5.dp))
        Column (Modifier.fillMaxWidth(0.8f)){
            Text("確認密碼", fontSize = 20.sp)
            OutlinedTextField(confirmText,{confirmText =it},
                Modifier.fillMaxWidth().height(49.dp),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                visualTransformation = PasswordVisualTransformation(),
                textStyle = TextStyle(fontSize = 15.sp,color =Color.Black),
            )
        }
        Spacer(Modifier.padding(5.dp))
        Row(Modifier.fillMaxWidth(0.6f)){
            Button({
                if(confirmText!=passwordText){
                    Toast.makeText(context,"密碼不一致",Toast.LENGTH_SHORT).show()
                }else{
                    scope.launch {
                        val response = APIManager.http("register","POST",JSONObject().apply {
                            put("username",usernameText)
                            put("password",passwordText)
                        }.toString())
                        if(response.first in 200..299){
                            Toast.makeText(context,"註冊成功，請重新登入",Toast.LENGTH_SHORT).show()
                            context.startActivity(Intent(context,MainActivity::class.java))
                        }else{
                            Toast.makeText(context,response.second?.replace("\"",""),Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            },Modifier.fillMaxWidth()){ Text("確認並註冊")}
        }
        Row(Modifier.fillMaxWidth(0.6f)){
            Button({
                context.startActivity(Intent(context,MainActivity::class.java))
            },Modifier.fillMaxWidth()){ Text("返回")}
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview2() {
    ContributionSysTheme {
        Greeting2()
    }
}