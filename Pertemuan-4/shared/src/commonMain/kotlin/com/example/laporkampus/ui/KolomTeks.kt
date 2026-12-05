package com.example.laporkampus.ui

import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

// Stateless: tidak menyimpan apa pun.
// Nilai turun lewat `value`, ketikan naik lewat `onValueChange`.
@Composable
fun KolomTeks(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
    )
}
