package com.example.pastibisa;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MateriAdapter extends RecyclerView.Adapter<MateriAdapter.ViewHolder> {

    private List<Materi> materiList;

    public MateriAdapter(List<Materi> materiList) {
        this.materiList = materiList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_materi, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Materi materi = materiList.get(position);
        holder.tvJudul.setText(materi.getJudul());
    }

    @Override
    public int getItemCount() {
        return materiList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvJudul;
        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvJudul = itemView.findViewById(R.id.tvJudulMateri);
        }
    }
}
