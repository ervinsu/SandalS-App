package com.shobaaa.id.shared.util

import kotlin.math.roundToLong

// 1223000.0 -> "Rp 1.223.000"
fun Double.toRupiah(): String {
  val grouped = roundToLong().toString()
    .reversed()
    .chunked(3)
    .joinToString(".")
    .reversed()
  return "Rp $grouped"
}
