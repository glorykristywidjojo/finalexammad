package com.example.finalexammad;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        SQLiteDatabase db = new DbHelper(this).getWritableDatabase();
        EditText username = findViewById(R.id.etUsername);
        EditText password = findViewById(R.id.etPassword);
        findViewById(R.id.btnLogin).setOnClickListener(v -> {
            Cursor c = db.rawQuery("SELECT id, name, role FROM users WHERE username=? AND password=?",
                    new String[]{username.getText().toString().trim(), password.getText().toString().trim()});
            if (c.moveToFirst()) {
                Class<?> target = c.getString(2).equals("student") ? StudentActivity.class : LecturerActivity.class;
                startActivity(new Intent(this, target).putExtra("userId", c.getInt(0)).putExtra("name", c.getString(1)));
                password.setText("");
            } else {
                Toast.makeText(this, "Wrong ID or password", Toast.LENGTH_SHORT).show();
            }
            c.close();
        });
        findViewById(R.id.btnStudent).setOnClickListener(v -> startActivity(new Intent(this, RegisterActivity.class).putExtra("role", "student")));
        findViewById(R.id.btnLecturer).setOnClickListener(v -> startActivity(new Intent(this, RegisterActivity.class).putExtra("role", "lecturer")));
    }
}