package com.example.impactify2.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.example.impactify2.R;

public class BantuanActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bantuan);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }

        TextView btnPanduan = findViewById(R.id.btnPanduan);
        TextView btnFAQ = findViewById(R.id.btnFAQ);

        btnPanduan.setOnClickListener(v -> {
            startActivity(new Intent(this, PanduanActivity.class));
            overridePendingTransition(0, 0);
        });

        btnFAQ.setOnClickListener(v -> {
            startActivity(new Intent(this, FAQActivity.class));
            overridePendingTransition(0, 0);
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    @Override
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }
}