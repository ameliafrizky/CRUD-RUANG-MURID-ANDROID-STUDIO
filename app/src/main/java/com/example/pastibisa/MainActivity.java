package com.example.pastibisa;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnKelas, btnMateri, btnForum, btnJadwal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnKelas = findViewById(R.id.btnKelas);
        btnMateri = findViewById(R.id.btnMateri);
        btnForum = findViewById(R.id.btnForum);
        btnJadwal = findViewById(R.id.btnJadwal);

        // tombol klik → langsung buka activity terkait
        btnKelas.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, KelasActivity.class)));
        btnMateri.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, MateriActivity.class)));
        btnForum.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, ForumActivity.class)));
        btnJadwal.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, JadwalActivity.class)));
    }
}
