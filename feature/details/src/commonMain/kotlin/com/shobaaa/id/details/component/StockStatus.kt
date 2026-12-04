package com.shobaaa.id.details.component

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import com.shobaaa.id.shared.FontSize
import com.shobaaa.id.shared.SurfaceError
import com.shobaaa.id.shared.TextPrimary
import com.shobaaa.id.shared.TextSecondary

private const val LOW_STOCK_THRESHOLD = 5

@Composable
fun StockStatus(
  modifier: Modifier = Modifier,
  stock: Int,
  fontSize: TextUnit = FontSize.REGULAR,
  textAlign: TextAlign? = null
) {
  Text(
    modifier = modifier,
    text = when {
      stock <= 0 -> "Sold out"
      stock <= LOW_STOCK_THRESHOLD -> "Only $stock left"
      else -> "In stock"
    },
    fontSize = fontSize,
    fontWeight = FontWeight.Medium,
    color = when {
      stock <= 0 -> SurfaceError
      stock <= LOW_STOCK_THRESHOLD -> TextSecondary
      else -> TextPrimary
    },
    textAlign = textAlign
  )
}
