package com.example.impactify2.activity;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.impactify2.R;
import com.example.impactify2.adapter.EventAdapter;
import com.example.impactify2.database.DatabaseHelper;
import com.example.impactify2.model.Event;

import java.util.ArrayList;
import java.util.List;

public class EventTersimpanActivity extends AppCompatActivity {

    private RecyclerView rvSavedEvents;
    private EventAdapter adapter;
    private List<Event> savedList;
    private DatabaseHelper dbHelper;
    private TextView tvEmptySaved;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_tersimpan);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Event Tersimpan");
        }

        rvSavedEvents = findViewById(R.id.rvSavedEvents);
        tvEmptySaved = findViewById(R.id.tvEmptySaved);
        dbHelper = new DatabaseHelper(this);
        
        savedList = new ArrayList<>();
        loadSavedEvents();

        adapter = new EventAdapter(this, savedList);
        rvSavedEvents.setLayoutManager(new GridLayoutManager(this, 2));
        rvSavedEvents.setAdapter(adapter);
    }

    private void loadSavedEvents() {
        savedList.clear();
        Cursor cursor = dbHelper.getAllSavedEvents();
        if (cursor != null && cursor.moveToFirst()) {
            do {
                String name = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_EVENT_NAME));
                String lokasi = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_LOKASI));
                String tanggal = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_TANGGAL));
                String harga = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_HARGA));
                String deskripsi = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_DESKRIPSI));
                String imageUrl = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_IMAGE_URL));
                
                savedList.add(new Event(name, lokasi, tanggal, harga, deskripsi, imageUrl));
            } while (cursor.moveToNext());
            cursor.close();
        }

        if (savedList.isEmpty()) {
            if (tvEmptySaved != null) tvEmptySaved.setVisibility(View.VISIBLE);
        } else {
            if (tvEmptySaved != null) tvEmptySaved.setVisibility(View.GONE);
        }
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