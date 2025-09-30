package dev.maxmeza.uisamplecmp.screens.detail

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage

@Composable
fun UserProfileScreen(userId: String, onNavigateToUsersList: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeContentPadding()
            .padding(horizontal = 16.dp)
        ,
    ) {
        AsyncImage(
            model = "https://images.pexels.com/photos/8285057/pexels-photo-8285057.jpeg?_gl=1*1atubnx*_ga*MTIyNTYwMzkxOC4xNzU5MTk4Mjc2*_ga_8JE65Q40S6*czE3NTkxOTgyNzUkbzEkZzEkdDE3NTkxOTgyNzkkajU2JGwwJGgw",
            contentDescription = "User Image",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .height(400.dp)
        )
        Text("Profile Screen $userId")
        Button(onClick = {
            onNavigateToUsersList()
        }) {
            Text("Go to UsersList")
        }
    }
}