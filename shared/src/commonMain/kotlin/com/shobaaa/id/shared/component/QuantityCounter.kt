package com.shobaaa.id.shared.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.shobaaa.id.shared.Alpha
import com.shobaaa.id.shared.FontSize
import com.shobaaa.id.shared.IconPrimary
import com.shobaaa.id.shared.Resources
import com.shobaaa.id.shared.SurfaceBrand
import com.shobaaa.id.shared.SurfaceLighter
import com.shobaaa.id.shared.TextPrimary
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

private const val MIN_QUANTITY = 1

@Composable
fun QuantityCounter(
  modifier: Modifier = Modifier,
  value: Int,
  maxValue: Int,
  onValueChange: (Int) -> Unit
) {
  Row(
    modifier = modifier,
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(8.dp)
  ) {
    CounterButton(
      icon = Resources.Icon.Minus,
      contentDescription = "Minus icon",
      enabled = value > MIN_QUANTITY,
      onClick = { onValueChange(value - 1) }
    )
    Box(
      modifier = Modifier
        .clip(RoundedCornerShape(size = 6.dp))
        .background(SurfaceLighter)
        .padding(all = 12.dp),
      contentAlignment = Alignment.Center
    ) {
      Text(
        text = "+$value",
        fontSize = FontSize.SMALL,
        lineHeight = FontSize.SMALL * 1,
        fontWeight = FontWeight.Medium,
        color = TextPrimary
      )
    }
    CounterButton(
      icon = Resources.Icon.Plus,
      contentDescription = "Plus icon",
      enabled = value < maxValue,
      onClick = { onValueChange(value + 1) }
    )
  }
}

@Composable
private fun CounterButton(
  icon: DrawableResource,
  contentDescription: String,
  enabled: Boolean,
  onClick: () -> Unit
) {
  Box(
    modifier = Modifier
      .clip(RoundedCornerShape(size = 6.dp))
      .alpha(if (enabled) Alpha.FULL else Alpha.DISABLED)
      .background(SurfaceBrand)
      .clickable(enabled = enabled) { onClick() }
      .padding(all = 12.dp),
    contentAlignment = Alignment.Center
  ) {
    Icon(
      modifier = Modifier.size(14.dp),
      painter = painterResource(icon),
      contentDescription = contentDescription,
      tint = IconPrimary
    )
  }
}
