package com.example.impactify2.activity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.example.impactify2.R;
import com.example.impactify2.adapter.EventAdapter;
import com.example.impactify2.database.DatabaseHelper;
import com.example.impactify2.model.Event;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.textfield.TextInputEditText;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;

public class HomeActivity extends AppCompatActivity {

    private RecyclerView rvTerdekat;
    private EventAdapter adapterTerdekat;
    private List<Event> listTerdekat;
    private BottomNavigationView bottomNav;
    private TextInputEditText etSearchHome;
    private TextView tvNamaUser, tvJamUser, tvLevelUser;
    private ProgressBar pbLevel;
    private CircleImageView imgProfileHome;
    private ImageView imgBannerEarth;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        dbHelper = new DatabaseHelper(this);

        rvTerdekat = findViewById(R.id.rvTerdekat);
        bottomNav = findViewById(R.id.bottomNav);
        etSearchHome = findViewById(R.id.etSearchHome);
        tvNamaUser = findViewById(R.id.tvNamaUser);
        tvJamUser = findViewById(R.id.tvJamUser);
        tvLevelUser = findViewById(R.id.tvLevelUser);
        pbLevel = findViewById(R.id.pbLevel);
        imgProfileHome = findViewById(R.id.imgProfileHome);
        imgBannerEarth = findViewById(R.id.imgBannerEarth);

        loadUserData();

        // Load Banner Bumi Kita
        Glide.with(this)
                .load("https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?q=80&w=800&auto=format&fit=crop")
                .centerCrop()
                .into(imgBannerEarth);

        // Data Terdekat
        listTerdekat = new ArrayList<>();
        listTerdekat.add(new Event("ONE DAY, THOUSAND SMILES", "Surabaya", "10 April", "Gratis", "Bantu anak panti asuhan...", "https://images.unsplash.com/photo-1488521787991-ed7bbaae773c?q=80&w=500&auto=format&fit=crop"));
        listTerdekat.add(new Event("SWARA SEMESTA", "Surabaya", "15 April", "Rp. 75.000", "Konser amal untuk bumi...", "https://images.unsplash.com/photo-1501281668745-f7f57925c3b4?q=80&w=500&auto=format&fit=crop"));
        listTerdekat.add(new Event("SOCIAL TOUR BUDAYA", "Batu, Malang", "17 Nov", "Rp. 25.000", "Jelajah budaya sambil beraksi sosial...", "https://images.unsplash.com/photo-1528605248644-14dd04022da1?q=80&w=500&auto=format&fit=crop"));
        
        // Update URL Taman Balekambang dengan foto taman hijau yang asri
        listTerdekat.add(new Event("Taman Balekambang", "Solo", "30 April", "Rp. 25.000", "Lestarikan budaya di Solo.", "https://images.unsplash.com/photo-1546410531-bb4caa6b424d?q=80&w=500&auto=format&fit=crop"));

        adapterTerdekat = new EventAdapter(this, listTerdekat);
        rvTerdekat.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        rvTerdekat.setAdapter(adapterTerdekat);

        if (etSearchHome != null) {
            etSearchHome.setFocusable(false);
            etSearchHome.setOnClickListener(v -> {
                Intent intent = new Intent(HomeActivity.this, SearchActivity.class);
                startActivity(intent);
                overridePendingTransition(0, 0);
            });
        }

        bottomNav.setSelectedItemId(R.id.nav_home);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) return true;
            
            Intent intent = null;
            if (id == R.id.nav_search) {
                intent = new Intent(this, SearchActivity.class);
            } else if (id == R.id.nav_my_event) {
                intent = new Intent(this, MyEventActivity.class);
            } else if (id == R.id.nav_profile) {
                intent = new Intent(this, ProfileActivity.class);
            }

            if (intent != null) {
                startActivity(intent);
                overridePendingTransition(0, 0);
                finish();
                return true;
            }
            return false;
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

                String namaDepan = namaLengkap.trim().split("\\s+")[0];
                if (tvNamaUser != null) tvNamaUser.setText(namaDepan);
                
                if (tvJamUser != null) tvJamUser.setText(String.valueOf(jamUser));
                if (tvLevelUser != null) tvLevelUser.setText("Level " + levelUser);
                if (pbLevel != null) pbLevel.setProgress(jamUser * 2);

                if (imagePath != null && !imagePath.isEmpty()) {
                    File file = new File(imagePath);
                    if (file.exists()) {
                        Glide.with(this)
                                .load(file)
                                .placeholder(R.drawable.ic_launcher_foreground)
                                .diskCacheStrategy(DiskCacheStrategy.NONE)
                                .skipMemoryCache(true)
                                .into(imgProfileHome);
                    } else {
                        imgProfileHome.setImageResource(R.drawable.ic_launcher_foreground);
                    }
                } else {
                    imgProfileHome.setImageResource(R.drawable.ic_launcher_foreground);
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