package com.example.perpustakaanunsia;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.perpustakaanunsia.fragment.BerandaFragment;
import com.example.perpustakaanunsia.fragment.PinjamanFragment;
import com.example.perpustakaanunsia.fragment.ProfilFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

/**
 * Dashboard utama. Menerima username & status dari LoginActivity,
 * lalu mengatur 3 fragment melalui BottomNavigationView.
 */
public class DashboardActivity extends AppCompatActivity {

    private String username;
    private String status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Ambil data dari Intent
        username = getIntent().getStringExtra("username");
        status = getIntent().getStringExtra("status");
        if (username == null) username = "Pengguna";
        if (status == null) status = "User";

        // Tombol logout di kanan atas toolbar
        findViewById(R.id.btnLogout).setOnClickListener(v -> logout());

        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_beranda) {
                tampilkanFragment(new BerandaFragment());
                return true;
            } else if (id == R.id.nav_pinjaman) {
                tampilkanFragment(new PinjamanFragment());
                return true;
            } else if (id == R.id.nav_profil) {
                tampilkanFragment(new ProfilFragment());
                return true;
            }
            return false;
        });

        // Fragment awal: Beranda
        if (savedInstanceState == null) {
            bottomNav.setSelectedItemId(R.id.nav_beranda);
        }
    }

    /**
     * Menampilkan fragment dengan mengirim username & status melalui arguments.
     */
    private void tampilkanFragment(Fragment fragment) {
        Bundle args = new Bundle();
        args.putString("username", username);
        args.putString("status", status);
        fragment.setArguments(args);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }

    private void logout() {
        Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
