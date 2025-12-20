package org.ttm.libraryapp

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import org.ttm.libraryapp.core.persistence.getDatabaseBuilderAndroid

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()

//        enableEdgeToEdge(
//            statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT,Color.BLACK),
//            navigationBarStyle = SystemBarStyle.light(
//                android.graphics.Color.WHITE,
//                android.graphics.Color.BLACK
//            )
//        )
        super.onCreate(savedInstanceState)

      //  val databaseBuilder = getDatabaseBuilderAndroid(this)

        setContent {
           // App(databaseBuilder)
            App()
        }
    }
}

//@Preview
//@Composable
//fun AppAndroidPreview() {
//    App()
//}