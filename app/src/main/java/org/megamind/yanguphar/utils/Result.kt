package org.megamind.yanguphar.utils

sealed class Result<out T> {

    object Loading : Result<Nothing>()
    data class Success<out T>(val data: T) : Result<T>()
    data class Error(val e: Throwable?) : Result<Nothing>()

}