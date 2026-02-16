package com.kuzmina.lab8_dz_recipecatalog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.kuzmina.lab8_dz_recipecatalog.model.Eda
import com.kuzmina.lab8_dz_recipecatalog.ui.theme.Lab8_DZ_RecipeCatalogTheme
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kuzmina.lab8_dz_recipecatalog.data.Datasource

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab8_DZ_RecipeCatalogTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    EdaCatalogApp()
                }

            }
        }
    }
}
@Composable
fun EdaCard(eda: Eda, modifier: Modifier= Modifier){
    Card(modifier=modifier){
        Column {
            Image(
                painter= painterResource(eda.imageResourceId),
                contentDescription = stringResource(eda.titleResourceId),
                modifier= Modifier
                    .fillMaxWidth()
                    .height(450.dp),
                contentScale = ContentScale.Crop)
            Text(
                text=stringResource(eda.titleResourceId),
                modifier= Modifier.padding(16.dp),
                style= MaterialTheme.typography.headlineSmall
            )
            Text(
                text=stringResource(eda.descriptionResourceId),
                modifier= Modifier.padding(start = 16.dp, end=16.dp, bottom = 16.dp),
                style= MaterialTheme.typography.bodyMedium
            )
        }
    }
}
@Composable
fun EdaList(edaList: List<Eda>, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier) {
        items(edaList) { eda ->
            EdaCard(
                eda=eda,
                modifier= Modifier.padding(8.dp)
            )
        }
    }
}
@Composable
fun EdaCatalogApp() {
    EdaList(
        edaList = Datasource().loadEdaList()
    )
}
@Preview(showBackground = true)
@Composable
private fun EdaCardPreview() {
    Eda_CatalogTheme {
        EdaCard(
            Eda(
                R.string.eda1,
                R.string.eda1_description,
                R.drawable.pizza1
            )
        )
    }
}

@Composable
fun Eda_CatalogTheme(content: @Composable () -> Unit) {
    TODO("Not yet implemented")
}

