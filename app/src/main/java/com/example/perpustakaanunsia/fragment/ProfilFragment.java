package com.example.perpustakaanunsia.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.perpustakaanunsia.R;
import com.google.android.material.card.MaterialCardView;

/**
 * Profil: info pengguna untuk semua. Admin mendapat tombol kelola tambahan,
 * User hanya melihat info dan catatan untuk menghubungi admin.
 */
public class ProfilFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profil, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        String username = "user";
        String status = "User";
        if (getArguments() != null) {
            username = getArguments().getString("username", username);
            status = getArguments().getString("status", status);
        }

        boolean isAdmin = "Admin".equals(status);

        TextView tvNama = view.findViewById(R.id.tvProfilNama);
        TextView tvStatus = view.findViewById(R.id.tvProfilStatus);
        TextView tvEmail = view.findViewById(R.id.tvProfilEmail);

        tvNama.setText(username);
        tvStatus.setText(status);
        tvEmail.setText(isAdmin ? "admin@sipus.com" : "user@sipus.com");
        tvStatus.setBackgroundResource(
                isAdmin ? R.drawable.bg_badge_green : R.drawable.bg_badge_orange);

        LinearLayout containerAdmin = view.findViewById(R.id.containerAdmin);
        MaterialCardView containerUser = view.findViewById(R.id.containerUser);

        if (isAdmin) {
            containerAdmin.setVisibility(View.VISIBLE);
            containerUser.setVisibility(View.GONE);

            Button btnKelolaBuku = view.findViewById(R.id.btnKelolaBuku);
            Button btnKelolaAnggota = view.findViewById(R.id.btnKelolaAnggota);
            Button btnLihatLaporan = view.findViewById(R.id.btnLihatLaporan);

            btnKelolaBuku.setOnClickListener(v -> toast("Fitur Kelola Buku"));
            btnKelolaAnggota.setOnClickListener(v -> toast("Fitur Kelola Anggota"));
            btnLihatLaporan.setOnClickListener(v -> toast("Fitur Laporan"));
        } else {
            containerAdmin.setVisibility(View.GONE);
            containerUser.setVisibility(View.VISIBLE);
        }
    }

    private void toast(String pesan) {
        Toast.makeText(getContext(), pesan, Toast.LENGTH_SHORT).show();
    }
}
