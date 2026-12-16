package com.example.finalexammad;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class AddActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add);
        SQLiteDatabase db = new DbHelper(this).getWritableDatabase();
        List<Integer> ids = new ArrayList<>();
        List<String> names = new ArrayList<>();
        Cursor c = db.rawQuery("SELECT id, name FROM users WHERE role='lecturer' ORDER BY name", null);
        while (c.moveToNext()) {
            ids.add(c.getInt(0));
            names.add(c.getString(1));
        }
        c.close();
        Spinner spinner = findViewById(R.id.spLecturer);
        spinner.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, names));
        EditText topic = findViewById(R.id.etTopic);
        EditText detail = findViewById(R.id.etDetail);
        findViewById(R.id.btnSave).setOnClickListener(v -> {
            String t = topic.getText().toString().trim();
            String d = detail.getText().toString().trim();
            if (ids.isEmpty() || t.isEmpty() || d.isEmpty()) {
                Toast.makeText(this, "Lecturer, topic, and detail are required", Toast.LENGTH_SHORT).show();
                return;
            }
            ContentValues values = new ContentValues();
            values.put("student_id", getIntent().getIntExtra("userId", 0));
            values.put("lecturer_id", ids.get(spinner.getSelectedItemPosition()));
            values.put("date", new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date()));
            values.put("topic", t);
            values.put("detail", d);
            db.insert("consultations", null, values);
            Toast.makeText(this, "Consultation saved", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}