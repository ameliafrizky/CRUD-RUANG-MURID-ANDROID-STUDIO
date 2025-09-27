package com.example.pastibisa;

import androidx.appcompat.app.AppCompatActivity;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;
import java.util.ArrayList;

public class DiskusiActivity extends AppCompatActivity {
    DataHelper dbHelper;
    Spinner spMateri;
    EditText etNama, etKomentar;
    Button btnAddKomentar;
    ListView lvKomentar;
    ArrayList<String> listMateri, listKomentar;
    ArrayAdapter<String> adapterMateri, adapterKomentar;
    int selectedMateriId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_diskusi);

        dbHelper = new DataHelper(this);
        spMateri = findViewById(R.id.spMateri);
        etNama = findViewById(R.id.etNama);
        etKomentar = findViewById(R.id.etKomentar);
        btnAddKomentar = findViewById(R.id.btnAddKomentar);
        lvKomentar = findViewById(R.id.lvKomentar);

        listMateri = new ArrayList<>();
        listKomentar = new ArrayList<>();
        adapterMateri = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, listMateri);
        adapterMateri.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        adapterKomentar = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listKomentar);

        spMateri.setAdapter(adapterMateri);
        lvKomentar.setAdapter(adapterKomentar);

        loadMateri();

        spMateri.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, android.view.View view, int position, long id) {
                String item = listMateri.get(position);
                selectedMateriId = Integer.parseInt(item.split(":")[0]);
                loadKomentar();
            }
            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });

        btnAddKomentar.setOnClickListener(v -> addKomentar());
    }

    private void loadMateri(){
        listMateri.clear();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM materi", null);
        while(cursor.moveToNext()){
            listMateri.add(cursor.getInt(0) + ":" + cursor.getString(1));
        }
        cursor.close();
        adapterMateri.notifyDataSetChanged();
    }

    private void loadKomentar(){
        listKomentar.clear();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM diskusi WHERE id_materi=?", new String[]{String.valueOf(selectedMateriId)});
        while(cursor.moveToNext()){
            String nama = cursor.getString(1);
            String komentar = cursor.getString(2);
            listKomentar.add(nama + ": " + komentar);
        }
        cursor.close();
        adapterKomentar.notifyDataSetChanged();
    }

    private void addKomentar(){
        String nama = etNama.getText().toString();
        String komentar = etKomentar.getText().toString();
        if(nama.isEmpty() || komentar.isEmpty()){ Toast.makeText(this,"Isi nama dan komentar!",Toast.LENGTH_SHORT).show(); return; }
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("nama_siswa", nama);
        cv.put("komentar", komentar);
        cv.put("id_materi", selectedMateriId);
        db.insert("diskusi", null, cv);
        Toast.makeText(this,"Komentar ditambahkan",Toast.LENGTH_SHORT).show();
        etNama.setText("");
        etKomentar.setText("");
        loadKomentar();
    }
}