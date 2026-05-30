package com.example.impactify2.activity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.impactify2.R;
import com.example.impactify2.database.DatabaseHelper;
import com.google.android.material.textfield.TextInputEditText;

public class UbahPasswordActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ubah_password);

        dbHelper = new DatabaseHelper(this);

        TextInputEditText etLama = findViewById(R.id.etPasswordLama);
        TextInputEditText etBaru = findViewById(R.id.etPasswordBaru);
        TextInputEditText etKonfirmasi = findViewById(R.id.etKonfirmasiPassword);
        Button btnSimpan = findViewById(R.id.btnSimpan);
        ImageButton btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> onBackPressed());

        btnSimpan.setOnClickListener(v -> {
            String lama = etLama.getText().toString().trim();
            String baru = etBaru.getText().toString().trim();
            String konfirmasi = etKonfirmasi.getText().toString().trim();

            if (lama.isEmpty() || baru.isEmpty() || konfirmasi.isEmpty()) {
                Toast.makeText(this, "Semua field harus diisi!", 
                    Toast.LENGTH_SHORT).show();
                return;
            }

            // Ambil email user yang sedang login
            SharedPreferences sharedPref = getSharedPreferences("UserPrefs", MODE_PRIVATE);
            String email = sharedPref.getString("email_user", "");

            // 1. Cek apakah password lama benar
            if (!dbHelper.checkLogin(email, lama)) {
                Toast.makeText(this, "Kata sandi lama salah!", Toast.LENGTH_SHORT).show();
                return;
            }

            // 2. Validasi password baru
            if (!baru.equals(konfirmasi)) {
                Toast.makeText(this, "Konfirmasi password baru tidak cocok!", Toast.LENGTH_SHORT).show();
                return;
            }
            if (baru.length() < 8) {
                Toast.makeText(this, "Password minimal 8 karakter!", Toast.LENGTH_SHORT).show();
                return;
            }

            // 3. Update ke database
            dbHelper.updatePassword(email, baru);

            Toast.makeText(this, "Kata Sandi Berhasil diubah", 
                Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    @Override
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }
}