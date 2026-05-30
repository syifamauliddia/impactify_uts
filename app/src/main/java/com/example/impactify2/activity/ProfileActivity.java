package com.example.impactify2.activity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.impactify2.R;
import com.example.impactify2.database.DatabaseHelper;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import de.hdodenhof.circleimageview.CircleImageView;

public class ProfileActivity extends AppCompatActivity {

    private Button btnKeluar;
    private TextView menuSertifikat, menuUbahPassword, menuBantuan, menuEventTersimpan;
    private TextView tvNama, tvLevel, tvJamSosial, tvEventSelesai;
    private CircleImageView imgProfile;
    private BottomNavigationView bottomNav;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        dbHelper = new DatabaseHelper(this);

        // Inisialisasi komponen
        btnKeluar = findViewById(R.id.btnKeluar);
        menuSertifikat = findViewById(R.id.menuSertifikat);
        menuUbahPassword = findViewById(R.id.menuUbahPassword);
        menuBantuan = findViewById(R.id.menuBantuan);
        menuEventTersimpan = findViewById(R.id.menuEventTersimpan);
        tvNama = findViewById(R.id.tvNama);
        tvLevel = findViewById(R.id.tvLevelValue);
        tvJamSosial = findViewById(R.id.tvJamSosialValue);
        tvEventSelesai = findViewById(R.id.tvEventSelesaiValue);
        imgProfile = findViewById(R.id.imgProfile);
        bottomNav = findViewById(R.id.bottomNav);

        loadUserData();

        // Klik Foto Profil -> Ke EditProfileActivity
        if (imgProfile != null) {
            imgProfile.setOnClickListener(v -> {
                Intent intent = new Intent(ProfileActivity.this, EditProfileActivity.class);
                startActivity(intent);
                overridePendingTransition(0, 0);
            });
        }

        // Set tab aktif ke Profile
        bottomNav.setSelectedItemId(R.id.nav_profile);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            Intent intent = null;
            if (id == R.id.nav_home) {
                intent = new Intent(ProfileActivity.this, HomeActivity.class);
            } else if (id == R.id.nav_search) {
                intent = new Intent(ProfileActivity.this, SearchActivity.class);
            } else if (id == R.id.nav_my_event) {
                intent = new Intent(ProfileActivity.this, MyEventActivity.class);
            } else if (id == R.id.nav_profile) {
                return true;
            }

            if (intent != null) {
                startActivity(intent);
                overridePendingTransition(0, 0);
                finish();
                return true;
            }
            return false;
        });

        // Tombol Keluar
        btnKeluar.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                .setMessage("Sebelum keluar, pastikan semua data sudah tersimpan agar tidak hilang.")
                .setPositiveButton("Keluar", (dialog, which) -> {
                    Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    overridePendingTransition(0, 0);
                })
                .setNegativeButton("Batal", null)
                .show();
        });

        // Menu klik listener
        menuSertifikat.setOnClickListener(v -> {
            startActivity(new Intent(ProfileActivity.this, SertifikatActivity.class));
            overridePendingTransition(0, 0);
        });

        menuUbahPassword.setOnClickListener(v -> {
            startActivity(new Intent(ProfileActivity.this, UbahPasswordActivity.class));
            overridePendingTransition(0, 0);
        });

        menuBantuan.setOnClickListener(v -> {
            startActivity(new Intent(ProfileActivity.this, BantuanActivity.class));
            overridePendingTransition(0, 0);
        });

        menuEventTersimpan.setOnClickListener(v -> {
            startActivity(new Intent(ProfileActivity.this, EventTersimpanActivity.class));
            overridePendingTransition(0, 0);
        });
    }

    private void loadUserData() {
        SharedPreferences sharedPref = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        String email = sharedPref.getString("email_user", "");
        
        if (!email.isEmpty()) {
            Cursor cursor = dbHelper.getUserProfile(email);
            if (cursor != null && cursor.moveToFirst()) {
                String namaLengkap = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_USER_FULLNAME));
                int jamUser = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_USER_JAM));
                int levelUser = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_USER_LEVEL));
                String imagePath = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_USER_IMAGE));

                if (tvNama != null) tvNama.setText(namaLengkap);
                if (tvLevel != null) tvLevel.setText(String.valueOf(levelUser));
                if (tvJamSosial != null) tvJamSosial.setText(jamUser + " Jam");
                if (tvEventSelesai != null) tvEventSelesai.setText("0 Event");

                // Load foto profil jika ada
                if (imagePath != null && !imagePath.isEmpty()) {
                    Glide.with(this)
                            .load(imagePath)
                            .placeholder(R.drawable.ic_launcher_foreground)
                            .into(imgProfile);
                }
                
                cursor.close();
            }
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadUserData();
    }

    @Override
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }
}