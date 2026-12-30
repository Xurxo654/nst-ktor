package nst.api

import kotlinx.serialization.Serializable

@Serializable
data class FormError(val message: String, val fieldErrors: List<FieldError> = emptyList())

@Serializable
data class FieldError(val field: String, val reason: ErrorReason, val message: String)

@Serializable
enum class ErrorReason {
    ALREADY_EXISTS, INVALID_FORMAT, REQUIRED
}