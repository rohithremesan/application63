package com.example.myapplication67.ui.util

sealed class ApiResult<T> {
    data class Success<T>(val data: T): ApiResult<T>()
    data class Error<T>(val errorMessage: String): ApiResult<T>()
    class Loading<T>: ApiResult<T>()
    class Initial<T>: ApiResult<T>()
}