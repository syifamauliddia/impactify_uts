package com.example.impactify2.activity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.impactify2.R;
import com.example.impactify2.database.DatabaseHelper;

public class SuccessActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_success);

        String namaEvent = getIntent().getStringExtra("namaEvent");
        
        // Ambil nama dari SharedPreferences
        SharedPreferences sharedPref = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        String namaUser = sharedPref.getString("nama_user", "User");

        // Simpan ke database SQLite
        DatabaseHelper dbHelper = new DatabaseHelper(this);
        dbHelper.addRegistration(namaEvent, namaUser);

        Button btnJoinWA = findViewById(R.id.btnJoinWA);
        Button btnKegiatanSaya = findViewById(R.id.btnKegiatanSaya);

        // Join WA
        btnJoinWA.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW,
                Uri.parse("https://wa.me/6281234567890"));
            startActivity(intent);
            // No need for overridePendingTransition for external intents usually, 
            // but for consistency with user request to remove animations "in app processes"
            overridePendingTransition(0, 0);
        });

        // Kegiatan Saya
        btnKegiatanSaya.setOnClickListener(v -> {
            Intent intent = new Intent(SuccessActivity.this, MyEventActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            overridePendingTransition(0, 0);
            finish();
        });
    }

    @Override
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }
}