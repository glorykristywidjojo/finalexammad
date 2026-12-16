package com.example.finalexammad;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class LecturerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lecturer);
        SQLiteDatabase db = new DbHelper(this).getWritableDatabase();
        TextView title = findViewById(R.id.tvTitle);
        title.setText("Hello, " + getIntent().getStringExtra("name"));
        findViewById(R.id.btnLogout).setOnClickListener(v -> finish());
        List<Integer> ids = new ArrayList<>();
        List<String> items = new ArrayList<>();
        Cursor c = db.rawQuery("SELECT id, username, name FROM users WHERE role='student' ORDER BY name", null);
        while (c.moveToNext()) {
            ids.add(c.getInt(0));
            items.add(c.getString(1) + " - " + c.getString(2));
        }
        c.close();
        ListView list = findViewById(R.id.listView);
        list.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, items));
        list.setOnItemClickListener((parent, view, position, id) -> startActivity(new Intent(this, ConsultationListActivity.class)
                .putExtra("studentId", ids.get(position))
                .putExtra("student", items.get(position))
                .putExtra("userId", getIntent().getIntExtra("userId", 0))));
    }
}