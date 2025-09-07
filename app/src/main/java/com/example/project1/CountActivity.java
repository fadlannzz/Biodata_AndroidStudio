package com.example.project1; // ganti dengan package project kamu

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class CountActivity extends AppCompatActivity {

    int counter = 0; // menyimpan angka
    TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_count); // ganti sesuai nama layout

        Button btnReset = findViewById(R.id.button);
        Button btnTambah = findViewById(R.id.button2);
        textView = findViewById(R.id.textView3);

        // Tombol Reset
        btnReset.setOnClickListener(v -> {
            counter = 0;
            textView.setText(String.valueOf(counter));

            // AlertDialog
            new AlertDialog.Builder(this)
                    .setTitle("Reset Berhasil")
                    .setMessage("Hitungan telah direset ke 0")
                    .setPositiveButton("OK", null)
                    .show();

        });

        // Tombol Tambah
        btnTambah.setOnClickListener(v -> {
            counter++;
            textView.setText(String.valueOf(counter));
        });


    }
}
