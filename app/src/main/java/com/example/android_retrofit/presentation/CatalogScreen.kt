package com.example.android_retrofit.presentation
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.android_retrofit.data.model.Catalog
import kotlinx.coroutines.flow.collectLatest

@Composable
fun  CatalogScreen(
    viewModel: CatalogViewModel,
    onNavigateToDetails: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val catalogList by viewModel.catalog.collectAsState()
    val context= LocalContext.current

    LaunchedEffect(viewModel.showError) {
        viewModel.showError.collectLatest { show->
            if (show){
                Toast.makeText(context, "Error", Toast.LENGTH_SHORT).show()
            }
        }
    }
    Scaffold(modifier=modifier) { paddingValues ->
        if (catalogList.isEmpty()) {
            Box(modifier.fillMaxSize(),
                contentAlignment = Alignment.Center){
                CircularProgressIndicator()
            }
        }else {
            Column(
                modifier.fillMaxWidth()
                    .padding(paddingValues)
                    .padding(6.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)

            ) {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(catalogList.size) { index ->
                        CatalogItem(
                            catalogList[index],

                            onClick = {onNavigateToDetails(catalogList[index].id)}
                        )

                    }
                }
            }
        }
    }

}
@Composable
fun CatalogItem(
    catalog: Catalog,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
){
    Card(
        modifier.padding(8.dp)
            .clickable{onClick()},
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row (
            modifier.fillMaxWidth()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ){
            AsyncImage(model= catalog.iconUrl,contentDescription = "image")
            Column(
                modifier.fillMaxSize()
                    .padding(start = 8.dp)
            ) {
                Text(catalog.name,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1)
                Text(catalog.category,
                    fontSize = 14.sp,
                    maxLines = 2)
            }
        }
    }
}