package com.example.impactify2.activity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.impactify2.R;
import com.example.impactify2.database.DatabaseHelper;
import com.google.android.material.textfield.TextInputEditText;

public class LoginActivity extends AppCompatActivity {

    private TextInputEditText etEmail, etPassword;
    private Button btnMasuk, btnTabDaftar, btnGoogle;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        dbHelper = new DatabaseHelper(this);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnMasuk = findViewById(R.id.btnMasuk);
        btnTabDaftar = findViewById(R.id.btnTabDaftar);
        btnGoogle = findViewById(R.id.btnGoogle);

        btnMasuk.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Email dan password tidak boleh kosong", Toast.LENGTH_SHORT).show();
            } else {
                // VALIDASI PASSWORD SECARA KETAT KE DATABASE
                if (dbHelper.checkLogin(email, password)) {
                    // Simpan email ke SharedPreferences sebagai session aktif
                    SharedPreferences sharedPref = getSharedPreferences("UserPrefs", MODE_PRIVATE);
                    SharedPreferences.Editor editor = sharedPref.edit();
                    editor.putString("email_user", email);
                    editor.apply();

                    Toast.makeText(this, "Selamat Datang!", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
                    startActivity(intent);
                    overridePendingTransition(0, 0);
                    finish();
                } else {
                    // Password salah atau email tidak terdaftar
                    Toast.makeText(this, "Email atau Kata Sandi salah!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnTabDaftar.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
            overridePendingTransition(0, 0);
        });

        btnGoogle.setOnClickListener(v -> {
            Toast.makeText(this, "Fitur Google Sign-In belum tersedia", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }
}