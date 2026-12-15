package id.ac.polbeng.arsyahkhairizal.junittest

import org.junit.Assert.assertEquals
import org.junit.Test
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class UtilsTest {
    @Test
    fun toSimpleString() {
        val dateFormat: DateFormat = SimpleDateFormat("MM/dd/yyyy", Locale.ENGLISH)
        var date: Date? = null
        try {
            date = dateFormat.parse("02/28/2018")
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        assertEquals("Wed, 28 Feb 2018", Utils.toSimpleString(date))
    }
}
