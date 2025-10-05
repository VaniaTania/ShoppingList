package com.example.shoppinglist.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.shoppinglist.R

@Composable
fun ProfileScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Image(
                    painter = painterResource(id = R.drawable.image_profile),
                    contentDescription = "Foto Profil",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text("Nama: Vannesa Tania", style = MaterialTheme.typography.bodyLarge)
                Text("NIM: 1004", style = MaterialTheme.typography.bodyMedium)
                Text("TTL: Padang, 6 Oktober 2005", style = MaterialTheme.typography.bodyMedium)
                Text("Hobi: Traveling, Main Game", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}
