package com.example.impactify2.adapter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.impactify2.R;
import com.example.impactify2.activity.DetailEventActivity;

import java.util.List;
import java.util.Map;

public class MyEventAdapter extends RecyclerView.Adapter<MyEventAdapter.ViewHolder> {
    private Context context;
    private List<Map<String, String>> listMyEvents;

    public MyEventAdapter(Context context, List<Map<String, String>> listMyEvents) {
        this.context = context;
        this.listMyEvents = listMyEvents;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_my_event, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Map<String, String> item = listMyEvents.get(position);
        
        String eventName = item.get("event_name");
        holder.tvNama.setText(eventName);
        holder.tvStatus.setText(item.get("status"));
        
        String lokasi = "Surabaya";
        String tanggal = "15 April";
        String harga = "Rp. 75.000";
        String deskripsi = "Deskripsi event...";
        String imageUrl = "https://images.unsplash.com/photo-1501281668745-f7f57925c3b4?q=80&w=500&auto=format&fit=crop";

        if (eventName != null) {
            if (eventName.equalsIgnoreCase("Swara Semesta")) {
                harga = "Rp. 75.000";
                lokasi = "📍 Surabaya";
                tanggal = "📅 15 April";
                imageUrl = "https://images.unsplash.com/photo-1501281668745-f7f57925c3b4?q=80&w=500&auto=format&fit=crop";
            } else if (eventName.equalsIgnoreCase("One Day Thousand Smiles")) {
                harga = "Gratis";
                lokasi = "📍 Surabaya";
                tanggal = "📅 10 April";
                imageUrl = "https://images.unsplash.com/photo-1488521787991-ed7bbaae773c?q=80&w=500&auto=format&fit=crop";
            } else if (eventName.equalsIgnoreCase("Social Tour Budaya")) {
                harga = "Rp. 25.000";
                lokasi = "📍 Malang";
                tanggal = "📅 17 Nov";
                imageUrl = "https://images.unsplash.com/photo-1528605248644-14dd04022da1?q=80&w=500&auto=format&fit=crop";
            } else if (eventName.equalsIgnoreCase("PENANAMAN MANGROVE")) {
                harga = "Gratis";
                lokasi = "📍 Semarang";
                tanggal = "📅 22 Mei";
                imageUrl = "https://images.unsplash.com/photo-1542601906990-b4d3fb778b09?q=80&w=500&auto=format&fit=crop";
            } else {
                harga = "Gratis";
                lokasi = "📍 Indonesia";
                tanggal = "📅 Segera";
                imageUrl = "https://images.unsplash.com/photo-1469571486292-0ba58a3f068b?q=80&w=500&auto=format&fit=crop";
            }
        }
        
        holder.tvHargaAtas.setText(harga);
        holder.tvHargaKecil.setText(harga);
        holder.tvLokasi.setText(lokasi);
        holder.tvTanggal.setText(tanggal);

        // Memuat gambar menggunakan Glide
        Glide.with(context)
                .load(imageUrl)
                .placeholder(R.drawable.ic_launcher_background)
                .centerCrop()
                .into(holder.imgEvent);
        
        if ("Selesai".equalsIgnoreCase(item.get("status"))) {
            holder.tvStatus.setBackgroundTintList(context.getColorStateList(R.color.green_primary));
            holder.tvStatus.setText("Sukses - Berhasil");
        } else {
            holder.tvStatus.setBackgroundTintList(context.getColorStateList(R.color.green_light));
            holder.tvStatus.setText("Sedang Proses");
        }

        final String finalNama = eventName;
        final String finalLokasi = lokasi.replace("📍 ", "");
        final String finalTanggal = tanggal.replace("📅 ", "");
        final String finalHarga = harga;
        final String finalDeskripsi = deskripsi;
        final String finalImageUrl = imageUrl;

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetailEventActivity.class);
            intent.putExtra("nama", finalNama);
            intent.putExtra("lokasi", finalLokasi);
            intent.putExtra("tanggal", finalTanggal);
            intent.putExtra("harga", finalHarga);
            intent.putExtra("deskripsi", finalDeskripsi);
            intent.putExtra("image_url", finalImageUrl);
            context.startActivity(intent);
            if (context instanceof Activity) {
                ((Activity) context).overridePendingTransition(0, 0);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listMyEvents.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvHargaAtas, tvNama, tvLokasi, tvTanggal, tvHargaKecil, tvStatus;
        ImageView imgEvent;
        
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvHargaAtas = itemView.findViewById(R.id.tvHargaMyEvent);
            tvNama = itemView.findViewById(R.id.tvNamaMyEvent);
            tvLokasi = itemView.findViewById(R.id.tvLokasiMyEvent);
            tvTanggal = itemView.findViewById(R.id.tvTanggalMyEvent);
            tvHargaKecil = itemView.findViewById(R.id.tvHargaKecilMyEvent);
            tvStatus = itemView.findViewById(R.id.tvStatusMyEvent);
            imgEvent = itemView.findViewById(R.id.imgMyEvent);
        }
    }
}