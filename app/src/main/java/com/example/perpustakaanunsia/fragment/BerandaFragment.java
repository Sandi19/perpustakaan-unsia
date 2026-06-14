package com.example.perpustakaanunsia.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.perpustakaanunsia.R;

/**
 * Beranda: menampilkan info pengguna, status akses, statistik, dan daftar buku terbaru.
 */
public class BerandaFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_beranda, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        String username = "Pengguna";
        String status = "User";
        if (getArguments() != null) {
            username = getArguments().getString("username", username);
            status = getArguments().getString("status", status);
        }

        TextView tvUsername = view.findViewById(R.id.tvUsername);
        TextView tvStatus = view.findViewById(R.id.tvStatus);
        TextView tvBadge = view.findViewById(R.id.tvBadge);
        TextView tvAccessInfo = view.findViewById(R.id.tvAccessInfo);

        tvUsername.setText(username);
        tvStatus.setText("Status Anda: " + status);

        boolean isAdmin = "Admin".equals(status);
        if (isAdmin) {
            tvBadge.setText("Akses Penuh");
            tvBadge.setBackgroundResource(R.drawable.bg_badge_green);
            tvAccessInfo.setText("Sebagai Admin, Anda dapat mengakses semua fitur.");
        } else {
            tvBadge.setText("Akses Terbatas");
            tvBadge.setBackgroundResource(R.drawable.bg_badge_orange);
            tvAccessInfo.setText("Sebagai User, Anda hanya dapat mengakses beberapa fitur.");
        }

        tampilkanDaftarBuku(view);
    }

    private void tampilkanDaftarBuku(View view) {
        LinearLayout container = view.findViewById(R.id.containerBuku);

        String[][] daftarBuku = {
                {"Laskar Pelangi", "Andrea Hirata", "2005"},
                {"Bumi Manusia", "Pramoedya Ananta Toer", "1980"},
                {"Negeri 5 Menara", "Ahmad Fuadi", "2009"},
                {"Perahu Kertas", "Dee Lestari", "2009"},
                {"Pulang", "Tere Liye", "2015"}
        };

        LayoutInflater inflater = LayoutInflater.from(getContext());
        for (String[] buku : daftarBuku) {
            View item = inflater.inflate(R.layout.item_buku, container, false);
            ((TextView) item.findViewById(R.id.tvJudul)).setText(buku[0]);
            ((TextView) item.findViewById(R.id.tvPengarang))
                    .setText(buku[1] + " • " + buku[2]);
            container.addView(item);
        }
    }
}
