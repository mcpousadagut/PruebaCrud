package com.example.pruebacrud.presentation.common

import android.os.Message

sealed  class UiState<T> {
     data class  Success <T>(val data: T): UiState<T>()
     data class  Error <T>(val message: String): UiState<T>()
}