package nst.api.models

fun String?.updateValue(update: String?): String? = when {
    update == null -> this
    update.isEmpty() -> null
    else -> update
}
