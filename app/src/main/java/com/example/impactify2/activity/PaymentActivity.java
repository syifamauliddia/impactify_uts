package com.example.impactify2.activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.impactify2.R;

public class PaymentActivity extends AppCompatActivity {

    private TextView tvTimer;
    private CountDownTimer countDownTimer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        String namaEvent = getIntent().getStringExtra("namaEvent");

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(namaEvent);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        tvTimer = findViewById(R.id.tvTimer);
        Button btnCek = findViewById(R.id.btnCekStatus);

        // Countdown timer 15 menit
        countDownTimer = new CountDownTimer(15 * 60 * 1000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                long menit = millisUntilFinished / 60000;
                long detik = (millisUntilFinished % 60000) / 1000;
                tvTimer.setText(String.format("00:%02d:%02d", menit, detik));
            }

            @Override
            public void onFinish() {
                tvTimer.setText("00:00:00");
            }
        }.start();

        // Cek status → anggap sukses → ke SuccessActivity
        btnCek.setOnClickListener(v -> {
            Intent intent = new Intent(PaymentActivity.this, SuccessActivity.class);
            intent.putExtra("namaEvent", namaEvent);
            // Hapus semua activity sebelumnya agar tidak bisa back ke payment
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            overridePendingTransition(0, 0);
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (countDownTimer != null) countDownTimer.cancel();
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