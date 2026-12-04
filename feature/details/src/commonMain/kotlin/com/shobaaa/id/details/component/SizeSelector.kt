package com.shobaaa.id.details.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.shobaaa.id.shared.Alpha
import com.shobaaa.id.shared.BorderIdle
import com.shobaaa.id.shared.BorderSecondary
import com.shobaaa.id.shared.FontSize
import com.shobaaa.id.shared.Surface
import com.shobaaa.id.shared.TextPrimary
import com.shobaaa.id.shared.TextSecondary
import com.shobaaa.id.shared.domain.ProductSize

@Composable
fun SizeSelector(
  sizes: List<ProductSize>,
  selectedSize: Int?,
  onSizeSelect: (Int) -> Unit
) {
  val availableSizes = sizes.filter { it.size != null }.sortedBy { it.size }
  val selectedStock = availableSizes.firstOrNull { it.size == selectedSize }?.stock

  Column(
    modifier = Modifier.fillMaxWidth(),
    horizontalAlignment = Alignment.CenterHorizontally
  ) {
    FlowRow(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
      verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
      availableSizes.forEach { productSize ->
        val size = productSize.size ?: return@forEach
        SizeTile(
          size = size,
          isSelected = size == selectedSize,
          isSoldOut = productSize.stock <= 0,
          onClick = { onSizeSelect(size) }
        )
      }
    }
    Spacer(modifier = Modifier.height(12.dp))
    if (selectedStock != null) {
      StockStatus(
        modifier = Modifier.fillMaxWidth(),
        stock = selectedStock,
        fontSize = FontSize.SMALL,
        textAlign = TextAlign.Center
      )
    } else {
      Text(
        modifier = Modifier
          .fillMaxWidth()
          .alpha(Alpha.HALF),
        text = "Select a size",
        fontSize = FontSize.SMALL,
        color = TextPrimary,
        textAlign = TextAlign.Center
      )
    }
  }
}

@Composable
private fun SizeTile(
  size: Int,
  isSelected: Boolean,
  isSoldOut: Boolean,
  onClick: () -> Unit
) {
  Box(
    modifier = Modifier
      .size(56.dp)
      .alpha(if (isSoldOut) Alpha.DISABLED else Alpha.FULL)
      .clip(RoundedCornerShape(size = 12.dp))
      .clickable(enabled = !isSoldOut) { onClick() }
      .background(Surface)
      .border(
        width = 1.dp,
        color = if (isSelected) BorderSecondary else BorderIdle,
        shape = RoundedCornerShape(size = 12.dp)
      ),
    contentAlignment = Alignment.Center
  ) {
    Text(
      text = size.toString(),
      fontSize = FontSize.EXTRA_REGULAR,
      fontWeight = FontWeight.Medium,
      color = if (isSelected) TextSecondary else TextPrimary,
      textDecoration = if (isSoldOut) TextDecoration.LineThrough else null
    )
  }
}
