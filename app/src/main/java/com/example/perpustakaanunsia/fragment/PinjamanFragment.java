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
 * Pinjaman: Admin melihat semua data (5), User hanya melihat miliknya (2).
 */
public class PinjamanFragment extends Fragment {

    // Data pinjaman: {namaPeminjam, judulBuku, tanggalPinjam, status}
    private static final String[][] SEMUA_PINJAMAN = {
            {"admin", "Laskar Pelangi", "01 Jun 2026", "Dipinjam"},
            {"user", "Bumi Manusia", "05 Jun 2026", "Dikembalikan"},
            {"admin", "Negeri 5 Menara", "10 Jun 2026", "Dipinjam"},
            {"user", "Perahu Kertas", "11 Jun 2026", "Dipinjam"},
            {"admin", "Pulang", "12 Jun 2026", "Dikembalikan"}
    };

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_pinjaman, container, false);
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

        TextView subtitle = view.findViewById(R.id.tvPinjamSubtitle);
        subtitle.setText(isAdmin
                ? "Menampilkan semua data pinjaman"
                : "Menampilkan pinjaman milik Anda");

        LinearLayout container = view.findViewById(R.id.containerPinjaman);
        LayoutInflater inflater = LayoutInflater.from(getContext());

        for (String[] pinjaman : SEMUA_PINJAMAN) {
            // User hanya melihat pinjaman miliknya
            if (!isAdmin && !pinjaman[0].equals(username)) {
                continue;
            }

            View item = inflater.inflate(R.layout.item_pinjaman, container, false);
            ((TextView) item.findViewById(R.id.tvJudulPinjam)).setText(pinjaman[1]);
            ((TextView) item.findViewById(R.id.tvPeminjam)).setText("Peminjam: " + pinjaman[0]);
            ((TextView) item.findViewById(R.id.tvTanggal))
                    .setText("Tanggal Pinjam: " + pinjaman[2]);

            TextView tvStatus = item.findViewById(R.id.tvStatusPinjam);
            tvStatus.setText(pinjaman[3]);
            if ("Dikembalikan".equals(pinjaman[3])) {
                tvStatus.setBackgroundResource(R.drawable.bg_badge_green);
            } else {
                tvStatus.setBackgroundResource(R.drawable.bg_badge_red);
            }

            container.addView(item);
        }
    }
}
