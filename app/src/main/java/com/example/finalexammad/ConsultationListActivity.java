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

public class ConsultationListActivity extends AppCompatActivity {

    private SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consultation_list);
        db = new DbHelper(this).getWritableDatabase();
        TextView title = findViewById(R.id.tvTitle);
        title.setText(getIntent().getStringExtra("student"));
    }

    @Override
    protected void onResume() {
        super.onResume();
        List<Integer> ids = new ArrayList<>();
        List<String> items = new ArrayList<>();
        Cursor c = db.rawQuery("SELECT id, date, topic, status FROM consultations WHERE student_id=? AND lecturer_id=? ORDER BY id DESC",
                new String[]{String.valueOf(getIntent().getIntExtra("studentId", 0)), String.valueOf(getIntent().getIntExtra("userId", 0))});
        while (c.moveToNext()) {
            ids.add(c.getInt(0));
            items.add(c.getString(1) + " | " + c.getString(2) + " (" + c.getString(3) + ")");
        }
        c.close();
        ListView list = findViewById(R.id.listView);
        list.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, items));
        list.setOnItemClickListener((parent, view, position, id) ->
                startActivity(new Intent(this, DetailActivity.class).putExtra("id", ids.get(position))));
    }
}