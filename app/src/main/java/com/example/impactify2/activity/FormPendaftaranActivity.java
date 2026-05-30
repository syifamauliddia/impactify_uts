package com.example.impactify2.activity;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.impactify2.R;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Calendar;

public class FormPendaftaranActivity extends AppCompatActivity {

    private TextInputEditText etNIK, etNamaLengkap, etKotaLahir,
            etTanggalLahir, etWhatsApp, etEmailDaftar;
    private Button btnLanjutkan;
    private String namaEvent, hargaEvent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_pendaftaran);

        // Ambil data event dari intent
        namaEvent = getIntent().getStringExtra("nama");
        hargaEvent = getIntent().getStringExtra("harga");

        // Setup toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(namaEvent);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Set total harga
        TextView tvTotal = findViewById(R.id.tvTotal);
        if (tvTotal != null) {
            tvTotal.setText(hargaEvent);
        }

        // Inisialisasi field
        etNIK = findViewById(R.id.etNIK);
        etNamaLengkap = findViewById(R.id.etNamaLengkap);
        etKotaLahir = findViewById(R.id.etKotaLahir);
        etTanggalLahir = findViewById(R.id.etTanggalLahir);
        etWhatsApp = findViewById(R.id.etWhatsApp);
        etEmailDaftar = findViewById(R.id.etEmailDaftar);
        btnLanjutkan = findViewById(R.id.btnLanjutkan);

        // DatePicker untuk tanggal lahir
        etTanggalLahir.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            new DatePickerDialog(this,
                (view, year, month, day) -> {
                    String tanggal = day + "/" + (month + 1) + "/" + year;
                    etTanggalLahir.setText(tanggal);
                },
                cal.get(Calendar.YEAR) - 20,
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            ).show();
        });

        // Tombol Lanjutkan → validasi → ke PaymentActivity
        btnLanjutkan.setOnClickListener(v -> {
            String nik = etNIK.getText().toString().trim();
            String nama = etNamaLengkap.getText().toString().trim();
            String kota = etKotaLahir.getText().toString().trim();
            String tgl = etTanggalLahir.getText().toString().trim();
            String wa = etWhatsApp.getText().toString().trim();
            String email = etEmailDaftar.getText().toString().trim();

            if (nik.isEmpty() || nama.isEmpty() || kota.isEmpty() ||
                    tgl.isEmpty() || wa.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Semua field harus diisi!", 
                    Toast.LENGTH_SHORT).show();
                return;
            }

            if (nik.length() != 16) {
                Toast.makeText(this, "NIK harus 16 digit!", 
                    Toast.LENGTH_SHORT).show();
                return;
            }

            // Lanjut ke PaymentActivity
            Intent intent = new Intent(this, PaymentActivity.class);
            intent.putExtra("nama", nama);
            intent.putExtra("namaEvent", namaEvent);
            intent.putExtra("harga", hargaEvent);
            startActivity(intent);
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