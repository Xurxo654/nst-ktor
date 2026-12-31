package nst.api.utils

import kotlinx.datetime.LocalDate
import kotlinx.datetime.format


enum class DatePrecision {
    YEAR, MONTH, DAY
}

data class NstDate(val date: LocalDate, val precision: DatePrecision)

fun NstDate.toDateString() : String {
    return when(this.precision) {
        DatePrecision.DAY -> this.date.toString()
        DatePrecision.MONTH -> this.date.format( LocalDate.Format { year(); chars("-"); monthNumber() })
        DatePrecision.YEAR -> this.date.format( LocalDate.Format { year() })
    }
}

fun parseNstDate(date: String): NstDate {
    val dashCount = date.count { it == '-' }
    val precision = when (dashCount) {
        0 -> DatePrecision.YEAR
        1 -> DatePrecision.MONTH
        2 -> DatePrecision.DAY
        else -> throw IllegalArgumentException("Invalid date format")
    }
    val suffix = "-01".repeat(2 - dashCount)
    return NstDate(LocalDate.parse(date+suffix), precision)
}