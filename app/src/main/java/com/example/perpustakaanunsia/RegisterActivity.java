package com.example.perpustakaanunsia;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Halaman register (hanya tampilan UI). Tombol Register tidak menyimpan data,
 * sesuai dokumen konsep — hanya menampilkan Toast.
 */
public class RegisterActivity extends AppCompatActivity {

    private EditText etUsername, etPassword;
    private Spinner spinnerStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etUsername = findViewById(R.id.etRegUsername);
        etPassword = findViewById(R.id.etRegPassword);
        spinnerStatus = findViewById(R.id.spinnerRegStatus);
        Button btnRegister = findViewById(R.id.btnRegister);
        Button btnReset = findViewById(R.id.btnRegReset);

        String[] statusList = {"Pilih Status", "Admin", "User"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, statusList);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStatus.setAdapter(adapter);

        // Register belum tersedia — hanya tampilkan Toast
        btnRegister.setOnClickListener(v ->
                Toast.makeText(this, "Fitur registrasi belum tersedia", Toast.LENGTH_SHORT).show());

        btnReset.setOnClickListener(v -> {
            etUsername.setText("");
            etPassword.setText("");
            spinnerStatus.setSelection(0);
        });

        // "Masuk di sini" → kembali ke LoginActivity
        findViewById(R.id.tvGoLogin).setOnClickListener(v -> finish());
    }
}
