package com.example.vkeduandroid.presentation.appscatalog

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.vkeduandroid.data.CatalogApp

@Composable
fun AppCatalogList(apps: List<CatalogApp>, onAppCardClick: () -> Unit) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp, 16.dp, 0.dp, 0.dp))
            .background(Color.White)
            .fillMaxWidth()
    ) {
        apps.forEachIndexed { index, app ->
            item {
                if (index != 0) HorizontalDivider(modifier = Modifier.padding(0.dp, 16.dp))
                AppCatalogCard(app, onClick = { onAppCardClick() })
            }
        }
    }
}

@Preview
@Composable
private fun Preview() {
    val apps = remember { List(10) { getCatalogApp() } }

    AppCatalogList(apps, {})
}