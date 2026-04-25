package com.moviles.examenmoviles.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.moviles.examenmoviles.ui.theme.AvailableBadgeBg
import com.moviles.examenmoviles.ui.theme.AvailableBadgeText
import com.moviles.examenmoviles.ui.theme.UnavailableBadgeBg
import com.moviles.examenmoviles.ui.theme.UnavailableBadgeText

@Composable
fun AvailabilityBadge(
    isAvailable: Boolean,
    modifier: Modifier = Modifier
) {
    val backgroundColor = if (isAvailable) AvailableBadgeBg else UnavailableBadgeBg
    val textColor = if (isAvailable) AvailableBadgeText else UnavailableBadgeText
    val text = if (isAvailable) "Available" else "Unavailable"

    Surface(
        color = backgroundColor,
        shape = RoundedCornerShape(16.dp),
        modifier = modifier
    ) {
        Text(
            text = text,
            color = textColor,
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}
