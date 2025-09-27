package com.example.pastibisa;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class KelasActivity extends AppCompatActivity {

    RecyclerView rvKelas;
    EditText etKelas;
    Button btnAdd;
    ArrayList<Kelas> kelasList;
    KelasAdapter adapter;
    DataHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kelas);

        rvKelas = findViewById(R.id.rvKelas);
        etKelas = findViewById(R.id.etKelas);
        btnAdd = findViewById(R.id.btnAddKelas);
        db = new DataHelper(this);
        kelasList = new ArrayList<>();

        // tambah kelas default
        Cursor cursor = db.getAllKelas();
        if(cursor.getCount() == 0){
            db.insertKelas("X RPL 1");
            db.insertKelas("X RPL 2");
            db.insertKelas("XI RPL 1");
            db.insertKelas("XI RPL 2");
            db.insertKelas("XII RPL 1");
        }

        loadKelas();

        btnAdd.setOnClickListener(v -> {
            String name = etKelas.getText().toString().trim();
            if(!name.isEmpty()){
                long id = db.insertKelas(name);
                kelasList.add(new Kelas((int)id, name));
                adapter.notifyItemInserted(kelasList.size() - 1);
                etKelas.setText("");
            } else {
                Toast.makeText(this, "Nama kelas kosong!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadKelas(){
        kelasList.clear();
        Cursor cursor = db.getAllKelas();
        if(cursor.moveToFirst()){
            do{
                int id = cursor.getInt(0);
                String name = cursor.getString(1);
                kelasList.add(new Kelas(id, name));
            } while(cursor.moveToNext());
        }

        adapter = new KelasAdapter(this, kelasList, db);
        rvKelas.setLayoutManager(new LinearLayoutManager(this));
        rvKelas.setAdapter(adapter);
    }
}
