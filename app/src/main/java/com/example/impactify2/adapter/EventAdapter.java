package com.example.impactify2.adapter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.impactify2.R;
import com.example.impactify2.activity.DetailEventActivity;
import com.example.impactify2.database.DatabaseHelper;
import com.example.impactify2.model.Event;

import java.util.List;

public class EventAdapter extends RecyclerView.Adapter<EventAdapter.ViewHolder> {

    private Context context;
    private List<Event> listEvent;
    private DatabaseHelper dbHelper;

    public EventAdapter(Context context, List<Event> listEvent) {
        this.context = context;
        this.listEvent = listEvent;
        this.dbHelper = new DatabaseHelper(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_event, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Event event = listEvent.get(position);

        holder.tvNama.setText(event.getNamaEvent());
        holder.tvLokasi.setText("📍 " + event.getLokasi());
        holder.tvTanggal.setText("📅 " + event.getTanggal());
        holder.tvHarga.setText(event.getHarga());
        
        // Menggunakan Glide untuk memuat gambar dari URL
        Glide.with(context)
                .load(event.getImageUrl())
                .placeholder(R.drawable.ic_launcher_background)
                .error(R.drawable.ic_launcher_background)
                .centerCrop()
                .into(holder.imgEvent);

        updateBookmarkIcon(holder.btnBookmark, dbHelper.isEventSaved(event.getNamaEvent()));

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetailEventActivity.class);
            intent.putExtra("nama", event.getNamaEvent());
            intent.putExtra("lokasi", event.getLokasi());
            intent.putExtra("tanggal", event.getTanggal());
            intent.putExtra("harga", event.getHarga());
            intent.putExtra("deskripsi", event.getDeskripsi());
            intent.putExtra("image_url", event.getImageUrl());
            context.startActivity(intent);
            if (context instanceof Activity) {
                ((Activity) context).overridePendingTransition(0, 0);
            }
        });

        holder.btnBookmark.setOnClickListener(v -> {
            if (!dbHelper.isEventSaved(event.getNamaEvent())) {
                dbHelper.saveEvent(
                        event.getNamaEvent(),
                        event.getLokasi(),
                        event.getTanggal(),
                        event.getHarga(),
                        event.getDeskripsi(),
                        event.getImageUrl()
                );
                updateBookmarkIcon(holder.btnBookmark, true);
                Toast.makeText(context, "Event disimpan!", Toast.LENGTH_SHORT).show();
            } else {
                dbHelper.unsaveEvent(event.getNamaEvent());
                updateBookmarkIcon(holder.btnBookmark, false);
                Toast.makeText(context, "Batal simpan event", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateBookmarkIcon(ImageView imageView, boolean isSaved) {
        if (isSaved) {
            imageView.setImageResource(android.R.drawable.btn_star_big_on);
            imageView.setColorFilter(ContextCompat.getColor(context, R.color.yellow_star));
        } else {
            imageView.setImageResource(android.R.drawable.btn_star_big_off);
            imageView.setColorFilter(ContextCompat.getColor(context, R.color.gray_hint));
        }
    }

    @Override
    public int getItemCount() {
        return listEvent.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgEvent, btnBookmark;
        TextView tvNama, tvLokasi, tvTanggal, tvHarga;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgEvent = itemView.findViewById(R.id.imgEvent);
            tvNama = itemView.findViewById(R.id.tvNamaEvent);
            tvLokasi = itemView.findViewById(R.id.tvLokasi);
            tvTanggal = itemView.findViewById(R.id.tvTanggal);
            tvHarga = itemView.findViewById(R.id.tvHarga);
            btnBookmark = itemView.findViewById(R.id.btnBookmark);
        }
    }
}