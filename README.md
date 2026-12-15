# Praktikum 14 — Penerapan Unit & UI Testing

- **Nama:** Arsyah Khairizal
- **NIM:** 6304240068
- **Program Studi:** D4 Rekayasa Perangkat Lunak — Politeknik Negeri Bengkalis
- **Mata Kuliah:** Pemrograman Mobile II
- **Package Prefix:** `id.ac.polbeng.arsyahkhairizal.*`

## Daftar Proyek

### 1. `JUnitTest` (`id.ac.polbeng.arsyahkhairizal.junittest`)
Implementasi aplikasi perhitungan balok (`CuboidModel`, `MainViewModel`, `MainActivity`, `Utils`) beserta pengujian otomatis:
- **Unit Test (`src/test`, JUnit 4 + Mockito 5.14.2) — 7/7 PASS:**
  - `MainViewModelTest`: `testVolume`, `testCircumference`, `testSurfaceArea`, `testMockVolume`, `testMockCircumference`, `testMockSurfaceArea`
  - `UtilsTest`: `toSimpleString`
- **UI Test (`src/androidTest`, Espresso) — 4 skenario terkompilasi bersih:**
  - `MainActivityTest`: `assertGetCircumference`, `assertGetSurfaceArea`, `assertGetVolume`, `assertEmptyInput`

### 2. `SQLiteExample` (`id.ac.polbeng.arsyahkhairizal.sqliteexample`) — Tugas Praktikum
Penerapan Unit Test & Espresso UI Test pada proyek Android **Data Mahasiswa (SQLite + RecyclerView)**:
- **Unit Test (`src/test`, JUnit 4 + Mockito 5.14.2) — 5/5 PASS:**
  - `StudentUnitTest`: `testStudentModelProperties`, `testDBContractConstants`, `testMockCreateStudent`, `testMockReadAndSearchStudents`, `testMockUpdateAndDeleteStudent`
- **UI Test (`src/androidTest`, Espresso) — 2 skenario terkompilasi bersih:**
  - `MainActivityTest`: `assertMainComponentsDisplayed`, `assertOpenCreateActivityAndAddStudent`

## Cara Menjalankan Pengujian

```bash
# Menjalankan seluruh Unit Test (JVM lokal)
./gradlew testDebugUnitTest

# Mem-build APK dan Instrumentation UI Test APK
./gradlew assembleDebug assembleDebugAndroidTest

# Menjalankan UI Test Espresso pada emulator / perangkat Android terhubung
./gradlew connectedDebugAndroidTest
```
