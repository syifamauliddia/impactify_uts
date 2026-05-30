package com.example.impactify2.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.impactify2.R;
import com.example.impactify2.adapter.EventAdapter;
import com.example.impactify2.model.Event;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.textfield.TextInputEditText;
import java.util.ArrayList;
import java.util.List;

public class SearchActivity extends AppCompatActivity {

    private RecyclerView rvSearchEvents;
    private EventAdapter adapter;
    private List<Event> listEvent;
    private List<Event> filteredList;
    private BottomNavigationView bottomNav;
    private TextInputEditText etSearchExplore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        rvSearchEvents = findViewById(R.id.rvSearchEvents);
        bottomNav = findViewById(R.id.bottomNav);
        etSearchExplore = findViewById(R.id.etSearchExplore);

        listEvent = new ArrayList<>();
        listEvent.add(new Event("One Day Thousand Smiles", "Surabaya", "10 April", "Gratis", "Bantu anak panti asuhan...", "https://images.unsplash.com/photo-1488521787991-ed7bbaae773c?q=80&w=500&auto=format&fit=crop"));
        listEvent.add(new Event("Swara Semesta", "Surabaya", "15 April", "Rp. 75.000", "Konser amal untuk bumi...", "https://images.unsplash.com/photo-1501281668745-f7f57925c3b4?q=80&w=500&auto=format&fit=crop"));
        listEvent.add(new Event("Social Tour Budaya", "Batu, Malang", "17 Nov", "Rp. 25.000", "Jelajah budaya sambil beraksi sosial...", "https://images.unsplash.com/photo-1528605248644-14dd04022da1?q=80&w=500&auto=format&fit=crop"));
        
        // Memperbarui URL Taman Balekambang dengan foto taman hijau yang asri (URL Stabil)
        listEvent.add(new Event("Taman Balekambang", "Solo", "30 April", "Rp. 25.000", "Lestarikan budaya di Solo.", "https://images.unsplash.com/photo-1585320806297-9794b3e4eeae?q=80&w=500&auto=format&fit=crop"));

        listEvent.add(new Event("Green Earth Action", "Jakarta", "22 April", "Gratis", "Aksi tanam pohon bersama.", "https://images.unsplash.com/photo-1542601906990-b4d3fb778b09?q=80&w=500&auto=format&fit=crop"));
        listEvent.add(new Event("Youth Education Camp", "Bandung", "5 Mei", "Rp. 50.000", "Camp pendidikan untuk remaja.", "https://images.unsplash.com/photo-1524178232363-1fb2b075b655?q=80&w=500&auto=format&fit=crop"));
        listEvent.add(new Event("Health for All", "Yogyakarta", "12 Mei", "Gratis", "Pemeriksaan kesehatan gratis.", "https://images.unsplash.com/photo-1505751172876-fa1923c5c528?q=80&w=500&auto=format&fit=crop"));
        listEvent.add(new Event("Clean Beach Initiative", "Bali", "20 Mei", "Gratis", "Membersihkan pantai dari sampah plastik.", "https://images.unsplash.com/photo-1618477461853-cf6ed80faba5?q=80&w=500&auto=format&fit=crop"));
        listEvent.add(new Event("Animal Shelter Support", "Semarang", "1 Juni", "Donasi", "Membantu operasional penampungan hewan.", "https://images.unsplash.com/photo-1548191265-cc70d3d45ba1?q=80&w=500&auto=format&fit=crop"));
        listEvent.add(new Event("Digital Literacy Workshop", "Makassar", "15 Juni", "Gratis", "Workshop literasi digital bagi lansia.", "https://images.unsplash.com/photo-1434030216411-0b793f4b4173?q=80&w=500&auto=format&fit=crop"));

        filteredList = new ArrayList<>(listEvent);
        adapter = new EventAdapter(this, filteredList);
        rvSearchEvents.setLayoutManager(new GridLayoutManager(this, 2));
        rvSearchEvents.setAdapter(adapter);

        if (etSearchExplore != null) {
            etSearchExplore.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    filter(s.toString());
                }
                @Override
                public void afterTextChanged(Editable s) {}
            });
        }

        bottomNav.setSelectedItemId(R.id.nav_search);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            Intent intent = null;
            if (id == R.id.nav_home) {
                intent = new Intent(this, HomeActivity.class);
            } else if (id == R.id.nav_my_event) {
                intent = new Intent(this, MyEventActivity.class);
            } else if (id == R.id.nav_profile) {
                intent = new Intent(this, ProfileActivity.class);
            }
            if (intent != null) {
                startActivity(intent);
                overridePendingTransition(0, 0);
                return true;
            }
            return id == R.id.nav_search;
        });
    }

    private void filter(String text) {
        filteredList.clear();
        for (Event event : listEvent) {
            if (event.getNamaEvent().toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(event);
            }
        }
        adapter.notifyDataSetChanged();
    }

    @Override
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }
}