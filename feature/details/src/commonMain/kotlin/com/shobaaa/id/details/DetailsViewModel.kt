package com.shobaaa.id.details

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shobaaa.id.data.domain.ProductRepository
import com.shobaaa.id.shared.domain.Product
import com.shobaaa.id.shared.util.RequestState
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn

class DetailsViewModel(
  private val productRepository: ProductRepository,
  private val savedStateHandle: SavedStateHandle
) : ViewModel() {
  val product = productRepository.readProductByIdFlow(
    savedStateHandle.get<String>("id") ?: ""
  ).stateIn(
    scope = viewModelScope,
    started = SharingStarted.WhileSubscribed(5000),
    initialValue = RequestState.Loading
  )

  var quantity by mutableStateOf(1)
    private set

  var selectedSize: Int? by mutableStateOf(null)
    private set

  fun updateQuantity(value: Int) {
    quantity = value
  }

  fun updateSize(value: Int) {
    selectedSize = value
    quantity = 1
  }

  fun maxQuantity(product: Product): Int {
    val stock = selectedSize
      ?.let { size -> product.size?.firstOrNull { it.size == size }?.stock }
      ?: product.totalStock
    return stock.coerceAtLeast(1)
  }
}
