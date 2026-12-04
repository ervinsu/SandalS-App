package com.shobaaa.id.details.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.shobaaa.id.shared.FontSize
import com.shobaaa.id.shared.SurfaceBrand
import com.shobaaa.id.shared.SurfaceDarker
import com.shobaaa.id.shared.SurfaceSecondary
import com.shobaaa.id.shared.TextPrimary
import com.shobaaa.id.shared.TextWhite
import com.shobaaa.id.shared.domain.Product

@Composable
fun ProductBadges(
  modifier: Modifier = Modifier,
  product: Product
) {
  FlowRow(
    modifier = modifier,
    horizontalArrangement = Arrangement.spacedBy(6.dp),
    verticalArrangement = Arrangement.spacedBy(6.dp)
  ) {
    if (product.isNew) {
      Badge(text = "New", containerColor = SurfaceBrand, contentColor = TextPrimary)
    }
    if (product.isDiscounted) {
      Badge(text = "Discount", containerColor = SurfaceSecondary, contentColor = TextWhite)
    }
    if (product.isPopular) {
      Badge(text = "Popular", containerColor = SurfaceDarker, contentColor = TextPrimary)
    }
  }
}

@Composable
private fun Badge(
  text: String,
  containerColor: Color,
  contentColor: Color
) {
  Text(
    modifier = Modifier
      .clip(RoundedCornerShape(size = 6.dp))
      .background(containerColor)
      .padding(horizontal = 8.dp, vertical = 4.dp),
    text = text,
    fontSize = FontSize.EXTRA_SMALL,
    fontWeight = FontWeight.Medium,
    color = contentColor
  )
}
