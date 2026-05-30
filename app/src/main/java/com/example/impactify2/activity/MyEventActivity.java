package com.example.impactify2.activity;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.impactify2.R;
import com.example.impactify2.adapter.MyEventAdapter;
import com.example.impactify2.database.DatabaseHelper;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MyEventActivity extends AppCompatActivity {

    private TabLayout tabLayout;
    private RecyclerView rvMyEvents;
    private TextView tvEmpty;
    private BottomNavigationView bottomNav;
    private DatabaseHelper dbHelper;
    private MyEventAdapter adapter;
    private List<Map<String, String>> eventList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_event);

        tabLayout = findViewById(R.id.tabLayout);
        rvMyEvents = findViewById(R.id.rvMyEvents);
        tvEmpty = findViewById(R.id.tvEmpty);
        bottomNav = findViewById(R.id.bottomNav);
        
        dbHelper = new DatabaseHelper(this);
        eventList = new ArrayList<>();
        
        rvMyEvents.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MyEventAdapter(this, eventList);
        rvMyEvents.setAdapter(adapter);

        // Load default tab (Sedang Proses)
        loadData("Sedang Proses");

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                if (tab.getPosition() == 0) {
                    loadData("Sedang Proses");
                } else {
                    loadData("Selesai");
                }
            }
            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });

        // Bottom nav
        bottomNav.setSelectedItemId(R.id.nav_my_event);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            Intent intent = null;
            if (id == R.id.nav_home) {
                intent = new Intent(this, HomeActivity.class);
            } else if (id == R.id.nav_profile) {
                intent = new Intent(this, ProfileActivity.class);
            } else if (id == R.id.nav_search) {
                intent = new Intent(this, SearchActivity.class);
            }
            
            if (intent != null) {
                startActivity(intent);
                overridePendingTransition(0, 0);
                return true;
            }
            return id == R.id.nav_my_event;
        });
    }

    private void loadData(String status) {
        eventList.clear();
        Cursor cursor = dbHelper.getRegistrationsByStatus(status);
        if (cursor != null && cursor.moveToFirst()) {
            do {
                Map<String, String> map = new HashMap<>();
                map.put("event_name", cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_EVENT_NAME)));
                map.put("status", cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_STATUS)));
                eventList.add(map);
            } while (cursor.moveToNext());
            cursor.close();
        }

        if (eventList.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            rvMyEvents.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            rvMyEvents.setVisibility(View.VISIBLE);
        }
        adapter.notifyDataSetChanged();
    }

    @Override
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }
}