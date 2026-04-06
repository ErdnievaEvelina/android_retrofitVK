package com.example.android_retrofit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.room.Room
import com.example.android_retrofit.data.AppDetailRepositoryImpl
import com.example.android_retrofit.data.CatalogRepositoryImpl
import com.example.android_retrofit.data.RetrofitInstance
import com.example.android_retrofit.data.local.AppDatabase
import com.example.android_retrofit.data.local.AppDetailsMapper
import com.example.android_retrofit.domain.usecase.GetAppDetailsUseCase
import com.example.android_retrofit.presentation.AppDetailScreen
import com.example.android_retrofit.presentation.AppDetailsViewModel
import com.example.android_retrofit.presentation.CatalogScreen
import com.example.android_retrofit.presentation.CatalogViewModel
import com.example.android_retrofit.ui.theme.Android_retrofitTheme
import kotlin.getValue

class MainActivity : ComponentActivity() {
    private val database by lazy {
        Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "app_database"
        ).build()
    }
    private val apiService by lazy { RetrofitInstance.api }

    private val catalogRepository by lazy {
        CatalogRepositoryImpl(apiService)
    }
    private val appDetailRepositoryImpl by lazy {
        AppDetailRepositoryImpl(
            apiService,
            database,
            AppDetailsMapper()
        )
    }
    private val getAppDetailsUseCase by lazy {
        GetAppDetailsUseCase(appDetailRepositoryImpl)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Android_retrofitTheme {
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = "catalog"
                ) {
                    composable("catalog") {
                        val catalogViewModel = remember {
                            CatalogViewModel(catalogRepository)
                        }
                        CatalogScreen(
                            viewModel = catalogViewModel,
                            onNavigateToDetails = { appId ->
                                navController.navigate("app_details/$appId")
                            }
                        )
                    }
                    composable(
                        route = "app_details/{appId}",
                        arguments = listOf(navArgument("appId") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val appId = backStackEntry.arguments?.getString("appId") ?: return@composable

                        val viewModel = remember {
                            AppDetailsViewModel(
                                getAppDetailsUseCase = getAppDetailsUseCase,
                                appId = appId
                            )
                        }

                        AppDetailScreen(
                            viewModel = viewModel,
                            onBackPressed = { navController.popBackStack() }
                        )
                    }
                }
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