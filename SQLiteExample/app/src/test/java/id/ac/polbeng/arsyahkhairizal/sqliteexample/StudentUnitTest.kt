package id.ac.polbeng.arsyahkhairizal.sqliteexample

import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.verify
import org.mockito.Mockito.`when`

class StudentUnitTest {

    private lateinit var dbHelper: StudentDBHelper
    private val dummyStudent = StudentModel(nim = "6304240068", name = "Arsyah Khairizal", age = "20")

    @Before
    fun setup() {
        dbHelper = mock(StudentDBHelper::class.java)
    }

    @Test
    fun testStudentModelProperties() {
        assertEquals("6304240068", dummyStudent.nim)
        assertEquals("Arsyah Khairizal", dummyStudent.name)
        assertEquals("20", dummyStudent.age)

        val updated = dummyStudent.copy(age = "21")
        assertEquals("21", updated.age)
        assertEquals("6304240068", updated.nim)
    }

    @Test
    fun testDBContractConstants() {
        assertEquals("students", DBContract.UserEntry.TABLE_NAME)
        assertEquals("nim", DBContract.UserEntry.COLUMN_NIM)
        assertEquals("name", DBContract.UserEntry.COLUMN_NAME)
        assertEquals("age", DBContract.UserEntry.COLUMN_AGE)
    }

    @Test
    fun testMockCreateStudent() {
        `when`(dbHelper.createStudent(dummyStudent)).thenReturn(1L)
        val rowId = dbHelper.createStudent(dummyStudent)
        verify(dbHelper).createStudent(dummyStudent)
        assertEquals(1L, rowId)
    }

    @Test
    fun testMockReadAndSearchStudents() {
        val expectedList = arrayListOf(dummyStudent)
        `when`(dbHelper.readStudents()).thenReturn(expectedList)
        `when`(dbHelper.searchStudentByName("Arsyah")).thenReturn(expectedList)

        val allStudents = dbHelper.readStudents()
        val foundStudents = dbHelper.searchStudentByName("Arsyah")

        verify(dbHelper).readStudents()
        verify(dbHelper).searchStudentByName("Arsyah")
        assertEquals(1, allStudents.size)
        assertEquals("Arsyah Khairizal", foundStudents[0].name)
    }

    @Test
    fun testMockUpdateAndDeleteStudent() {
        val updatedStudent = dummyStudent.copy(name = "Arsyah Khairizal Updated", age = "21")
        `when`(dbHelper.updateStudent(updatedStudent)).thenReturn(1)
        `when`(dbHelper.deleteStudent("6304240068")).thenReturn(1)

        val updatedRows = dbHelper.updateStudent(updatedStudent)
        val deletedRows = dbHelper.deleteStudent("6304240068")

        verify(dbHelper).updateStudent(updatedStudent)
        verify(dbHelper).deleteStudent("6304240068")
        assertEquals(1, updatedRows)
        assertEquals(1, deletedRows)
    }
}
