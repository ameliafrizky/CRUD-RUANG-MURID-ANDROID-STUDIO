package com.example.pastibisa;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class KomentarAdapter extends RecyclerView.Adapter<KomentarAdapter.ViewHolder> {

    private Context context;
    private List<Komentar> komentarList;

    public KomentarAdapter(Context context, List<Komentar> komentarList){
        this.context = context;
        this.komentarList = komentarList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(context).inflate(R.layout.item_komentar, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position){
        Komentar komentar = komentarList.get(position);
        holder.tvNama.setText(komentar.getNamaSiswa());
        holder.tvKomentar.setText(komentar.getKomentar());
    }

    @Override
    public int getItemCount(){
        return komentarList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder{
        TextView tvNama, tvKomentar;
        public ViewHolder(@NonNull View itemView){
            super(itemView);
            tvNama = itemView.findViewById(R.id.tvNamaSiswa);
            tvKomentar = itemView.findViewById(R.id.tvKomentar);
        }
    }
}