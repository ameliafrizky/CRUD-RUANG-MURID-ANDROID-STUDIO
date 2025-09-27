package com.example.pastibisa;

import android.app.AlertDialog;
import android.content.Context;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class ForumAdapter extends RecyclerView.Adapter<ForumAdapter.ViewHolder> {

    Context context;
    ArrayList<Forum> forumList;
    DataHelper db;

    public ForumAdapter(Context context, ArrayList<Forum> forumList, DataHelper db) {
        this.context = context;
        this.forumList = forumList;
        this.db = db;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_forum, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Forum forum = forumList.get(position);
        holder.tvContent.setText(forum.getContent());

        holder.itemView.setOnClickListener(v -> showEditDeleteDialog(forum, position));
    }

    @Override
    public int getItemCount() {
        return forumList.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvContent;
        public ViewHolder(View itemView) {
            super(itemView);
            tvContent = itemView.findViewById(R.id.tv_forum_content);
        }
    }

    private void showEditDeleteDialog(Forum forum, int position){
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Update / Delete");

        EditText input = new EditText(context);
        input.setText(forum.getContent());
        LinearLayout layout = new LinearLayout(context);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50,40,50,10);
        layout.addView(input);

        builder.setView(layout);

        builder.setPositiveButton("Update", (dialog, which) -> {
            String newContent = input.getText().toString().trim();
            if(!newContent.isEmpty()){
                db.updateForum(forum.getId(), newContent);
                forum.setContent(newContent);
                notifyItemChanged(position);
            }
        });

        builder.setNegativeButton("Delete", (dialog, which) -> {
            db.deleteForum(forum.getId());
            forumList.remove(position);
            notifyItemRemoved(position);
        });

        builder.show();
    }
}
