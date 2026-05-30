package com.example.impactify2.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.bumptech.glide.Glide;
import com.example.impactify2.R;
import com.google.android.material.tabs.TabLayout;

public class DetailEventActivity extends AppCompatActivity {

    private TextView tvNama, tvDeskripsi;
    private ImageView imgEvent;
    private Button btnDaftar;
    private Toolbar toolbar;
    private TabLayout tabLayout;

    private String deskripsiText;
    private String syaratText = "Syarat Umum:\n" +
            "• Terbuka untuk umum (minimal usia 17 tahun)\n" +
            "• Memiliki minat pada kegiatan sosial, lingkungan, atau kreatif\n" +
            "• Bersedia mengikuti seluruh rangkaian kegiatan\n" +
            "• Mampu bekerja sama dalam tim\n\n" +
            "Ketentuan:\n" +
            "• Wajib mengisi formulir pendaftaran dengan benar\n" +
            "• Mengikuti briefing sebelum kegiatan berlangsung\n" +
            "• Mematuhi seluruh peraturan panitia";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_event);

        toolbar = findViewById(R.id.toolbar);
        tvNama = findViewById(R.id.tvNamaEvent);
        tvDeskripsi = findViewById(R.id.tvDeskripsi);
        imgEvent = findViewById(R.id.imgEvent);
        btnDaftar = findViewById(R.id.btnDaftar);
        tabLayout = findViewById(R.id.tabLayout);

        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        String nama = getIntent().getStringExtra("nama");
        String harga = getIntent().getStringExtra("harga");
        String imageUrl = getIntent().getStringExtra("image_url");
        deskripsiText = getIntent().getStringExtra("deskripsi");

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(nama);
        }
        tvNama.setText(nama);
        tvDeskripsi.setText(deskripsiText);

        // Memuat gambar menggunakan Glide
        Glide.with(this)
                .load(imageUrl)
                .placeholder(R.drawable.green_light_bg) // Placeholder warna hijau muda
                .error(R.drawable.ic_launcher_background)
                .centerCrop()
                .into(imgEvent);

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                if (tab.getPosition() == 0) {
                    tvDeskripsi.setText(deskripsiText);
                } else {
                    tvDeskripsi.setText(syaratText);
                }
            }
            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });

        btnDaftar.setOnClickListener(v -> {
            Intent intent = new Intent(DetailEventActivity.this, FormPendaftaranActivity.class);
            intent.putExtra("nama", nama);
            intent.putExtra("harga", harga);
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