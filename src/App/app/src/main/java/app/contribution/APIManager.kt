package app.contribution

import android.window.BackEvent
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URL

class APIManager {
    companion object{
        val BASE_URL = "http://192.168.0.67:5102/"
        suspend fun http(url:String,method:String="GET",body:String?=null)= withContext(Dispatchers.IO){
            try{
                val conn = URL(BASE_URL+url).openConnection() as HttpURLConnection
                conn.requestMethod = method
                if(body!=null){
                    conn.doOutput = true
                    conn.setRequestProperty("content-type","application/json")
                    conn.outputStream.use { it.write(body.toByteArray()) }
                }
                val code = conn.responseCode
                val msg = (if(code in 200..299) conn.inputStream else conn.errorStream).bufferedReader().readText()
                code to msg
            }catch (ex:Exception){
                0 to ex.message
            }
        }
    }
}