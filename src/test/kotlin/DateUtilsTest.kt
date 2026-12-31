package nst.api

import kotlinx.datetime.LocalDate
import nst.api.utils.DatePrecision
import nst.api.utils.NstDate
import nst.api.utils.parseNstDate
import nst.api.utils.toDateString
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith


class DateUtilsTest {

    @Test
    fun `should return partial year`() {
        val date = NstDate(LocalDate.parse("2020-01-01"), DatePrecision.YEAR)
        assertEquals("2020", date.toDateString())
    }

    @Test
    fun `should return partial month`() {
        val date = NstDate(LocalDate.parse("2020-01-01"), DatePrecision.MONTH)
        assertEquals("2020-01", date.toDateString())
    }

    @Test
    fun `should return full date`() {
        val date = NstDate(LocalDate.parse("2020-01-01"), DatePrecision.DAY)
        assertEquals("2020-01-01", date.toDateString())
    }

    @Test
    fun `parse year precision`() {
        val date = parseNstDate("2020")
        val expected = NstDate(LocalDate.parse("2020-01-01"), DatePrecision.YEAR)
        assertEquals(expected, date)
    }

    @Test
    fun `parse month precision`() {
        val date = parseNstDate("2020-04")
        val expected = NstDate(LocalDate.parse("2020-04-01"), DatePrecision.MONTH)
        assertEquals(expected, date)
    }

    @Test
    fun `parse day precision`() {
        val date = parseNstDate("2020-04-06")
        val expected = NstDate(LocalDate.parse("2020-04-06"), DatePrecision.DAY)
        assertEquals(expected, date)
    }

    @Test
    fun `should throw when too many dashes`() {
        assertFailsWith<IllegalArgumentException> { parseNstDate("2020-04-06-08") }
    }

    @Test
    fun `should throw when bad date is passed`() {
        assertFailsWith<IllegalArgumentException> { parseNstDate("2020-13-06") }
        assertFailsWith<IllegalArgumentException> { parseNstDate("2020-02-31") }
        assertFailsWith<IllegalArgumentException> { parseNstDate("20-04-31") }
        assertFailsWith<IllegalArgumentException> { parseNstDate("20-04-06") }
    }

}