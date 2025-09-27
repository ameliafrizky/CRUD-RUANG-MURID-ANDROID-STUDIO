package com.example.pastibisa;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class KelasAdapter extends RecyclerView.Adapter<KelasAdapter.ViewHolder> {

    private Context context;
    private ArrayList<Kelas> kelasList;
    private DataHelper db;

    public KelasAdapter(Context context, ArrayList<Kelas> kelasList, DataHelper db){
        this.context = context;
        this.kelasList = kelasList;
        this.db = db;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_kelas, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Kelas kelas = kelasList.get(position);
        holder.tvName.setText(kelas.getName());

        // update & delete
        holder.itemView.setOnClickListener(v -> showEditDeleteDialog(kelas.getId(), kelas.getName(), position));

        holder.btnDelete.setOnClickListener(v -> {
            db.deleteKelas(kelas.getId());
            kelasList.remove(position);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, kelasList.size());
        });
    }

    @Override
    public int getItemCount() {
        return kelasList.size();
    }

    private void showEditDeleteDialog(int id, String currentName, int position){
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Update Kelas");

        EditText input = new EditText(context);
        input.setText(currentName);
        LinearLayout layout = new LinearLayout(context);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50,40,50,10);
        layout.addView(input);

        builder.setView(layout);

        builder.setPositiveButton("Update", (dialog, which) -> {
            String newName = input.getText().toString().trim();
            if(!newName.isEmpty()){
                db.updateKelas(id, newName);
                kelasList.get(position).setName(newName);
                notifyItemChanged(position);
            }
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    static class ViewHolder extends RecyclerView.ViewHolder{
        TextView tvName;
        ImageButton btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_nama_kelas);
            btnDelete = itemView.findViewById(R.id.btn_delete_kelas);
        }
    }
}
