package com.example.pastibisa;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;
import android.widget.LinearLayout;
import java.util.ArrayList;

public class ForumActivity extends AppCompatActivity {

    EditText etForum;
    Button btnAddForum;
    ListView listViewForum;

    ArrayList<String> forumList;
    ArrayAdapter<String> adapter;
    DataHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forum);

        // init view
        etForum = findViewById(R.id.etForum);
        btnAddForum = findViewById(R.id.btnAddForum);
        listViewForum = findViewById(R.id.listViewForum);

        db = new DataHelper(this);
        forumList = new ArrayList<>();

        loadForum();

        btnAddForum.setOnClickListener(v -> {
            String text = etForum.getText().toString().trim();
            if(!text.isEmpty()){
                db.insertForum(text); // pastiin DataHelper lo udah ada insertForum
                forumList.add(text);
                adapter.notifyDataSetChanged();
                etForum.setText("");
            } else {
                Toast.makeText(this, "Postingan kosong!", Toast.LENGTH_SHORT).show();
            }
        });

        listViewForum.setOnItemClickListener((parent, view, position, id) -> {
            Cursor cursor = db.getAllForum(); // pastiin ada getAllForum
            if(cursor.moveToPosition(position)){
                int forumId = cursor.getInt(0);
                String content = cursor.getString(1);
                showEditDeleteDialog(forumId, content);
            }
        });
    }

    private void loadForum(){
        forumList.clear();
        Cursor cursor = db.getAllForum();
        if(cursor.moveToFirst()){
            do{
                forumList.add(cursor.getString(1));
            }while(cursor.moveToNext());
        }
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, forumList);
        listViewForum.setAdapter(adapter);
    }

    private void showEditDeleteDialog(int id, String currentContent){
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Update / Delete");

        EditText input = new EditText(this);
        input.setText(currentContent);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50,40,50,10);
        layout.addView(input);

        builder.setView(layout);

        builder.setPositiveButton("Update", (dialog, which) -> {
            String newContent = input.getText().toString().trim();
            if(!newContent.isEmpty()){
                db.updateForum(id, newContent); // pastiin ada updateForum di DataHelper
                loadForum();
            }
        });

        builder.setNegativeButton("Delete", (dialog, which) -> {
            db.deleteForum(id); // pastiin ada deleteForum di DataHelper
            loadForum();
        });

        builder.show();
    }
}
