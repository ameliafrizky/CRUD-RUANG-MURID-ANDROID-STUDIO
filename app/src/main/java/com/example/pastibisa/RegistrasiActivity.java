package com.example.pastibisa;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class RegistrasiActivity extends AppCompatActivity {

    DataHelper dbHelper;
    EditText etUsername, etPassword;
    Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registrasi);

        dbHelper = new DataHelper(this);
        etUsername = findViewById(R.id.etUsernameRegister);
        etPassword = findViewById(R.id.etPasswordRegister);
        btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> registerUser());
    }

    private void registerUser() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if(username.isEmpty() || password.isEmpty()){
            Toast.makeText(this,"Isi username dan password!", Toast.LENGTH_SHORT).show();
            return;
        }

        long result = dbHelper.insertUser(username, password);
        if(result > 0){
            Toast.makeText(this,"Registrasi berhasil!", Toast.LENGTH_SHORT).show();
            finish(); // balik ke login
        } else {
            Toast.makeText(this,"Gagal registrasi!", Toast.LENGTH_SHORT).show();
        }
    }
}
