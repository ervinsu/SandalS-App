package com.shobaaa.id.details.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.shobaaa.id.shared.Alpha
import com.shobaaa.id.shared.BorderIdle
import com.shobaaa.id.shared.FontSize
import com.shobaaa.id.shared.TextPrimary
import com.shobaaa.id.shared.domain.Product
import com.shobaaa.id.shared.domain.ProductCategory

@Composable
fun ProductSpecs(
  modifier: Modifier = Modifier,
  product: Product
) {
  val sizes = product.size.orEmpty().mapNotNull { it.size }.distinct().sorted()

  Column(modifier = modifier.fillMaxWidth()) {
    Text(
      text = "Product details",
      fontSize = FontSize.EXTRA_REGULAR,
      fontWeight = FontWeight.Medium,
      color = TextPrimary
    )
    Spacer(modifier = Modifier.height(8.dp))
    SpecRow(label = "Category") {
      SpecValue(text = ProductCategory.valueOf(product.category).title)
    }
    if (product.color.isNotBlank()) {
      SpecRow(label = "Color") {
        SpecValue(text = product.color)
      }
    }
    if (sizes.isNotEmpty()) {
      SpecRow(label = "Sizes") {
        SpecValue(text = sizes.joinToString(", "))
      }
    }
    SpecRow(label = "Stock", showDivider = false) {
      StockStatus(stock = product.totalStock)
    }
  }
}

@Composable
private fun SpecRow(
  label: String,
  showDivider: Boolean = true,
  value: @Composable () -> Unit
) {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .padding(vertical = 10.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.SpaceBetween
  ) {
    Text(
      modifier = Modifier.alpha(Alpha.HALF),
      text = label,
      fontSize = FontSize.REGULAR,
      color = TextPrimary
    )
    value()
  }
  if (showDivider) {
    HorizontalDivider(color = BorderIdle)
  }
}

@Composable
private fun SpecValue(text: String) {
  Text(
    text = text,
    fontSize = FontSize.REGULAR,
    fontWeight = FontWeight.Medium,
    color = TextPrimary
  )
}
