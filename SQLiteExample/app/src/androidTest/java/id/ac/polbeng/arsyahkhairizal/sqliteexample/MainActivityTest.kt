package id.ac.polbeng.arsyahkhairizal.sqliteexample

import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.internal.runner.junit4.AndroidJUnit4ClassRunner
import org.hamcrest.Matchers.containsString
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4ClassRunner::class)
class MainActivityTest {

    @Before
    fun setup() {
        ActivityScenario.launch(MainActivity::class.java)
    }

    @Test
    fun assertMainComponentsDisplayed() {
        onView(withId(R.id.etNama)).check(matches(isDisplayed()))
        onView(withId(R.id.btnCari)).check(matches(isDisplayed()))
        onView(withId(R.id.tvHasilPencarian)).check(matches(isDisplayed()))
        onView(withId(R.id.rvStudents)).check(matches(isDisplayed()))
        onView(withId(R.id.btnTambah)).check(matches(isDisplayed()))
    }

    @Test
    fun assertOpenCreateActivityAndAddStudent() {
        onView(withId(R.id.btnTambah)).perform(click())
        onView(withId(R.id.tvJudul)).check(matches(isDisplayed()))
        onView(withId(R.id.etNIM)).perform(replaceText("6304249999"), closeSoftKeyboard())
        onView(withId(R.id.etNama)).perform(replaceText("Mahasiswa Uji Espresso"), closeSoftKeyboard())
        onView(withId(R.id.etUmur)).perform(replaceText("20"), closeSoftKeyboard())
        onView(withId(R.id.btnSimpan)).check(matches(isDisplayed()))
        onView(withId(R.id.btnSimpan)).perform(click())

        onView(withId(R.id.etNama)).perform(typeText("Mahasiswa Uji"), closeSoftKeyboard())
        onView(withId(R.id.btnCari)).perform(click())
        onView(withId(R.id.tvHasilPencarian)).check(matches(withText(containsString("Ditemukan"))))
    }
}
