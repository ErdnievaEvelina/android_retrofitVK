package com.example.android_retrofit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.android_retrofit.data.CatalogRepositoryImpl
import com.example.android_retrofit.data.RetrofitInstance
import com.example.android_retrofit.presentation.CatalogScreen
import com.example.android_retrofit.presentation.CatalogViewModel
import com.example.android_retrofit.ui.theme.Android_retrofitTheme

class MainActivity : ComponentActivity() {
    private val viewModel: CatalogViewModel by lazy {
        val repository = CatalogRepositoryImpl(RetrofitInstance.api)
        CatalogViewModel(repository)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Android_retrofitTheme {
                CatalogScreen(viewModel)
            }
        }
    }

}




@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Android_retrofitTheme {

    }
}