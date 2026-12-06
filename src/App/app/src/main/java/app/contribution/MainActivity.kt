package app.contribution

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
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
import kotlinx.coroutines.launch
import kotlinx.serialization.internal.throwMissingFieldException
import org.json.JSONObject
import java.net.URLEncoder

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
    var usernameText by remember{ mutableStateOf("Teacher")}
    var passwordText by remember { mutableStateOf("teacher") }
    var isShowing by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().background(Color.White), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally){
        Image(painterResource(R.drawable.makerteam),"",Modifier.size(250.dp))
        Spacer(Modifier.padding(5.dp))
        Column(Modifier.fillMaxWidth(0.8f)) {
            Text("帳號", fontSize = 20.sp,color = Color.Black )
            OutlinedTextField(usernameText,{usernameText =it},Modifier.fillMaxWidth().height(49.dp), singleLine = true, textStyle = TextStyle(fontSize = 15.sp, color = Color.Black))
        }
        Spacer(Modifier.padding(5.dp))
        Column (Modifier.fillMaxWidth(0.8f)){
            Text("密碼", fontSize = 20.sp,color = Color.Black)
            if(isShowing){
                OutlinedTextField(passwordText,{passwordText =it},
                    Modifier.fillMaxWidth().height(49.dp),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    textStyle = TextStyle(fontSize = 15.sp, color = Color.Black),
                )
            }else{
                OutlinedTextField(passwordText,{passwordText =it},
                    Modifier.fillMaxWidth().height(49.dp),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    visualTransformation = PasswordVisualTransformation(),
                    textStyle = TextStyle(fontSize = 15.sp,color =Color.Black),

                )
            }
        }
        Spacer(Modifier.padding(10.dp))
        Row(Modifier.fillMaxWidth(0.6f)){
            Button({
                scope.launch {
                    val response = APIManager.http("login","POST",JSONObject().apply {
                        put("username",usernameText)
                        put("password",passwordText)
                    }.toString())
                    if(response.first in 200..299){
                        var jsonObject = JSONObject(response.second)
                        var encodeno =URLEncoder.encode(jsonObject.optInt("accountNo").toString(),"UTF-8")
                        CurrentUser.AccountNo = encodeno.toInt()
                        var dd = APIManager.http("detectRole?inputNo=${encodeno}","GET",null)
                        if(dd.first==200){
                            Toast.makeText(context,"Hello Developer",Toast.LENGTH_SHORT).show()
                        }
                        else if(dd.first == 100){
                            Toast.makeText(context,"登入成功，身分：老師",Toast.LENGTH_SHORT).show()
                        }
                        else if(dd.first == 300){
                            Toast.makeText(context,"登入成功",Toast.LENGTH_SHORT).show()
                            context.startActivity(Intent(context,TestUC::class.java))
                        }
                        else{
                            Toast.makeText(context,"input error",Toast.LENGTH_SHORT).show()
                        }

                    }else{
                        Toast.makeText(context,response.second?.replace("\"",""),Toast.LENGTH_SHORT).show()
                    }
                }
            },Modifier.fillMaxWidth() ,shape = RoundedCornerShape(15.dp)) { Text("登入", fontSize = 15.sp) }
        }
        Spacer(Modifier.padding(2.dp))
        Row(Modifier.fillMaxWidth(0.6f)) {
            Button({
                context.startActivity(Intent(context,RegisterUC::class.java))
            },Modifier.fillMaxWidth(), shape = RoundedCornerShape(15.dp)) { Text("註冊", fontSize = 15.sp) }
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