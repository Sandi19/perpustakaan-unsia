package com.example.perpustakaanunsia;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Layar pembuka selama 3 detik, lalu berpindah ke LoginActivity.
 */
public class SplashScreenActivity extends AppCompatActivity {

    private static final long DURASI_SPLASH = 3000L; // 3 detik

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            startActivity(new Intent(SplashScreenActivity.this, LoginActivity.class));
            finish(); // agar tidak bisa kembali ke splash dengan tombol back
        }, DURASI_SPLASH);
    }
}
