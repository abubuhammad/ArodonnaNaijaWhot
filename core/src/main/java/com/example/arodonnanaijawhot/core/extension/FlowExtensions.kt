package com.example.arodonnanaijawhot.core.extension

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collect
import timber.log.Timber

/**
 * Extension to safely collect Flow values with error handling.
 */
suspend fun <T> Flow<T>.safeCollect(
    onError: suspend (Throwable) -> Unit = { Timber.e(it, "Flow error") },
    onValue: suspend (T) -> Unit,
) {
    this.catch { error -> onError(error) }
        .collect { value -> onValue(value) }
}

/**
 * Extension to convert a nullable value to a Result.
 */
fun <T> T?.toResultOrNull(
    nullErrorMessage: String = "Value is null"
): Result<T> = if (this != null) {
    Result.success(this)
} else {
    Result.failure(Exception(nullErrorMessage))
}