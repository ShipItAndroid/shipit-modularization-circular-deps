package dev.shipit.broken.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ProfileScreen(repository: ProfileRepository) {
    val user = repository.currentUser()
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(user.name, fontSize = 30.sp)
        Text(user.address.street, fontSize = 22.sp)
        Text(user.address.city, fontSize = 22.sp)
        Text(
            text = "Recent orders: not available",
            fontSize = 22.sp,
            color = Color(0xFFFF8A80),
        )
        Text(
            text = "Needs :broken:orders, which already depends " +
                "on profile through checkout and cart. " +
                "Adding it closes a cycle.",
            fontSize = 18.sp,
        )
    }
}
