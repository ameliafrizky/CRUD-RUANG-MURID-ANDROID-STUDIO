package com.example.pastibisa;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MateriActivity extends AppCompatActivity {

    DataHelper db;
    ListView listView;
    ArrayList<String> materiList;
    ArrayAdapter<String> adapter;
    EditText etMateri;
    Button btnAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_materi);

        db = new DataHelper(this);
        listView = findViewById(R.id.listViewMateri);
        etMateri = findViewById(R.id.etMateri);
        btnAdd = findViewById(R.id.btnAddMateri);
        materiList = new ArrayList<>();

        loadMateri();

        btnAdd.setOnClickListener(v -> {
            String title = etMateri.getText().toString();
            if(!title.isEmpty()){
                db.insertMateri(title);
                etMateri.setText("");
                loadMateri();
            } else Toast.makeText(this, "Judul materi kosong!", Toast.LENGTH_SHORT).show();
        });

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Cursor cursor = db.getAllMateri();
            if(cursor.moveToPosition(position)){
                int materiId = cursor.getInt(0);
                String title = cursor.getString(1);
                showEditDeleteDialog(materiId, title);
            }
        });
    }

    private void loadMateri(){
        materiList.clear();
        Cursor cursor = db.getAllMateri();
        if(cursor.moveToFirst()){
            do{ materiList.add(cursor.getString(1)); } while(cursor.moveToNext());
        }
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, materiList);
        listView.setAdapter(adapter);
    }

    private void showEditDeleteDialog(int id, String currentTitle){
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Update / Delete");

        EditText input = new EditText(this);
        input.setText(currentTitle);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50,40,50,10);
        layout.addView(input);

        builder.setView(layout);

        builder.setPositiveButton("Update", (dialog, which) -> {
            String newTitle = input.getText().toString();
            if(!newTitle.isEmpty()){
                db.updateMateri(id, newTitle);
                loadMateri();
            }
        });

        builder.setNegativeButton("Delete", (dialog, which) -> {
            db.deleteMateri(id);
            loadMateri();
        });

        builder.show();
    }
}
