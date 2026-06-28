package com.example.learntogether

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.learntogether.ui.theme.LearnTogetherTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.style.TextAlign

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            LearnTogetherTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    JetpackTutorial( Topic= stringResource(R.string.jetpack_compose_tutorial),
                                  line1= stringResource(R.string.jetpack_info1),
                                 line2= stringResource(R.string.jetpack_info2),
                                 image=painterResource(R.drawable.bg_compose_background)
                    )
                }
            }
        }
    }
}

@Composable
fun JetpackTutorial(Topic: String, line1: String, line2:String, image : Painter ,modifier: Modifier = Modifier) {
    Column(modifier = modifier){
        Image(painter=image, contentDescription = null)
        Text(
            text = Topic,
            fontSize = 25.sp,
            modifier = modifier.padding(16.dp)
         )
      Text(
          text=line1,
          modifier=modifier.padding(start = 16.dp,end=16.dp),
          textAlign = TextAlign.Justify
      )
    Text(
        text=line2,
        modifier=modifier.padding(16.dp)
    )
}
}
//@Composable
//fun JetpackImage(Topic: String,line1: String,line2 : String,modifier: Modifier=Modifier) {
//    val image =
//    Box(modifier) {
//        Image(
//            painter = image,
//            contentDescription = null
//        )
//        JetpackTutorial(
//            Topic = Topic,
//            line1 = line1,
//            line2 = line2
//        )
//    }
//}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LearnTogetherTheme {
        JetpackTutorial(Topic=stringResource(R.string.jetpack_compose_tutorial),
            line1=stringResource(R.string.jetpack_info1),
            line2=stringResource(R.string.jetpack_info2),
            image=painterResource(R.drawable.bg_compose_background)
        )
    }
}