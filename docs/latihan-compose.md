# Latihan Compose Multiplatform

## 1. SapaanPelapor

`shared/src/commonMain/kotlin/com/example/dokumentasip3/ui/SapaanPelapor.kt`

Composable ini dipakai oleh `App()` sehingga otomatis tampil di Desktop dan Android.

## 2. Memanggil composable dari fungsi biasa

Kode awal (`latihan/PemanggilSapaan.kt`):

```kotlin
fun tampilkanSapaanPelapor() {
    SapaanPelapor(namaPelapor = "Budi")
}
```

Pesan error compiler:

```text
e: .../latihan/PemanggilSapaan.kt:6:5 Functions which invoke @Composable functions
   must be marked with the @Composable annotation
e: .../latihan/PemanggilSapaan.kt:7:5 @Composable invocations can only happen from
   the context of a @Composable function
```

Penyebab: `SapaanPelapor` adalah fungsi `@Composable`, sehingga hanya boleh dipanggil
dari konteks composable juga.

Perbaikan: tambahkan anotasi `@Composable` pada fungsi pemanggil.

```kotlin
@Composable
fun tampilkanSapaanPelapor() {
    SapaanPelapor(namaPelapor = "Budi")
}
```

## 3. TombolAksi

`shared/src/commonMain/kotlin/com/example/dokumentasip3/ui/TombolAksi.kt`

Berisi satu `Button`, satu `OutlinedButton`, dan satu `TextButton` dalam satu `Row`.
