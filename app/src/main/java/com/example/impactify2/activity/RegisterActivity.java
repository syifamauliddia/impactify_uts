package com.example.impactify2.activity;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.impactify2.R;
import com.example.impactify2.database.DatabaseHelper;
import com.google.android.material.textfield.TextInputEditText;

public class RegisterActivity extends AppCompatActivity {

    private TextInputEditText etNama, etEmail, etPassword, etKonfirmasi;
    private Button btnDaftar, btnRelawan, btnPenyelenggara;
    private String selectedRole = "relawan"; 
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        dbHelper = new DatabaseHelper(this);

        etNama = findViewById(R.id.etNama);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etKonfirmasi = findViewById(R.id.etKonfirmasi);
        btnDaftar = findViewById(R.id.btnDaftar);
        btnRelawan = findViewById(R.id.btnRelawan);
        btnPenyelenggara = findViewById(R.id.btnPenyelenggara);

        // Restore click logic for role buttons
        btnRelawan.setOnClickListener(v -> {
            selectedRole = "relawan";
            btnRelawan.setBackgroundTintList(ColorStateList.valueOf(getColor(R.color.green_primary)));
            btnRelawan.setTextColor(getColor(R.color.white));
            btnPenyelenggara.setBackgroundTintList(ColorStateList.valueOf(getColor(R.color.green_light)));
            btnPenyelenggara.setTextColor(getColor(R.color.green_primary));
        });

        btnPenyelenggara.setOnClickListener(v -> {
            selectedRole = "penyelenggara";
            btnPenyelenggara.setBackgroundTintList(ColorStateList.valueOf(getColor(R.color.green_primary)));
            btnPenyelenggara.setTextColor(getColor(R.color.white));
            btnRelawan.setBackgroundTintList(ColorStateList.valueOf(getColor(R.color.green_light)));
            btnRelawan.setTextColor(getColor(R.color.green_primary));
        });

        findViewById(R.id.btnTabMasuk).setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
        
        findViewById(R.id.tvMasuk).setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });

        btnDaftar.setOnClickListener(v -> {
            String nama = etNama.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();
            String konf = etKonfirmasi.getText().toString().trim();

            if (nama.isEmpty() || email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Lengkapi semua data!", Toast.LENGTH_SHORT).show();
            } else if (!pass.equals(konf)) {
                Toast.makeText(this, "Konfirmasi password tidak cocok!", Toast.LENGTH_SHORT).show();
            } else if (pass.length() < 8) {
                Toast.makeText(this, "Password minimal 8 karakter!", Toast.LENGTH_SHORT).show();
            } else {
                dbHelper.registerUser(nama, email, pass);
                Toast.makeText(this, "Daftar Berhasil! Silakan Login", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, LoginActivity.class));
                finish();
            }
        });
    }
}