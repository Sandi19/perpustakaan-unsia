package com.example.perpustakaanunsia;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Halaman login dengan username, password, dan spinner status (Admin/User).
 * Kredensial bersifat hardcoded sesuai dokumen konsep.
 */
public class LoginActivity extends AppCompatActivity {

    private EditText etUsername, etPassword;
    private Spinner spinnerStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        spinnerStatus = findViewById(R.id.spinnerStatus);
        Button btnLogin = findViewById(R.id.btnLogin);
        Button btnReset = findViewById(R.id.btnReset);

        // Isi spinner status
        String[] statusList = {"Pilih Status", "Admin", "User"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, statusList);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStatus.setAdapter(adapter);

        btnLogin.setOnClickListener(v -> prosesLogin());

        btnReset.setOnClickListener(v -> {
            etUsername.setText("");
            etPassword.setText("");
            spinnerStatus.setSelection(0);
        });

        // Navigasi ke halaman register
        findViewById(R.id.tvGoRegister).setOnClickListener(v ->
                startActivity(new Intent(LoginActivity.this, RegisterActivity.class)));
    }

    private void prosesLogin() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String status = spinnerStatus.getSelectedItem().toString();

        // Validasi field kosong
        if (TextUtils.isEmpty(username) || TextUtils.isEmpty(password)
                || status.equals("Pilih Status")) {
            Toast.makeText(this, "Semua field harus diisi", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean loginAdmin = username.equals("admin") && password.equals("admin123")
                && status.equals("Admin");
        boolean loginUser = username.equals("user") && password.equals("user123")
                && status.equals("User");

        if (loginAdmin || loginUser) {
            Intent intent = new Intent(this, DashboardActivity.class);
            intent.putExtra("username", username);
            intent.putExtra("status", status);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Username atau password salah", Toast.LENGTH_SHORT).show();
        }
    }
}
