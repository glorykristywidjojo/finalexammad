package com.example.finalexammad;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        SQLiteDatabase db = new DbHelper(this).getWritableDatabase();
        String role = getIntent().getStringExtra("role");
        boolean student = "student".equals(role);
        TextView title = findViewById(R.id.tvTitle);
        EditText username = findViewById(R.id.etUsername);
        EditText name = findViewById(R.id.etName);
        EditText password = findViewById(R.id.etPassword);
        title.setText(student ? "Register Student" : "Register Lecturer");
        username.setHint(student ? "Student ID" : "Lecturer ID");
        findViewById(R.id.btnSave).setOnClickListener(v -> {
            ContentValues values = new ContentValues();
            values.put("username", username.getText().toString().trim());
            values.put("name", name.getText().toString().trim());
            values.put("password", password.getText().toString().trim());
            values.put("role", role);
            if (values.getAsString("username").isEmpty() || values.getAsString("name").isEmpty() || values.getAsString("password").isEmpty()) {
                Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show();
            } else if (db.insert("users", null, values) == -1) {
                Toast.makeText(this, "ID is already registered", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Registration successful", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}