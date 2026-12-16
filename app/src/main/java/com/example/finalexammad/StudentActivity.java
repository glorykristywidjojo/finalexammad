package com.example.finalexammad;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class StudentActivity extends AppCompatActivity {

    private SQLiteDatabase db;
    private int userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student);
        db = new DbHelper(this).getWritableDatabase();
        userId = getIntent().getIntExtra("userId", 0);
        TextView title = findViewById(R.id.tvTitle);
        title.setText("Hello, " + getIntent().getStringExtra("name"));
        findViewById(R.id.btnAdd).setOnClickListener(v -> openAdd());
        findViewById(R.id.btnLogout).setOnClickListener(v -> finish());
        checkReminder();
    }

    @Override
    protected void onResume() {
        super.onResume();
        List<String> items = new ArrayList<>();
        List<String> details = new ArrayList<>();
        Cursor c = db.rawQuery("SELECT c.date, c.topic, c.detail, c.feedback, c.status, u.name FROM consultations c JOIN users u ON u.id=c.lecturer_id WHERE c.student_id=? ORDER BY c.id DESC",
                new String[]{String.valueOf(userId)});
        while (c.moveToNext()) {
            items.add(c.getString(0) + " | " + c.getString(1) + " (" + c.getString(4) + ")");
            details.add("Lecturer: " + c.getString(5) + "\nTopic: " + c.getString(1) + "\nDetail: " + c.getString(2)
                    + "\nStatus: " + c.getString(4) + "\nFeedback: " + c.getString(3));
        }
        c.close();
        ListView list = findViewById(R.id.listView);
        list.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, items));
        list.setOnItemClickListener((parent, view, position, id) -> new AlertDialog.Builder(this)
                .setTitle("Consultation Detail")
                .setMessage(details.get(position))
                .setPositiveButton("OK", null)
                .show());
    }

    private void openAdd() {
        startActivity(new Intent(this, AddActivity.class).putExtra("userId", userId));
    }

    private void checkReminder() {
        Calendar now = Calendar.getInstance();
        int year = now.get(Calendar.YEAR);
        int month = now.get(Calendar.MONTH) + 1;
        String start = month >= 9 ? year + "-09-01" : month == 1 ? (year - 1) + "-09-01" : year + "-02-01";
        Cursor c = db.rawQuery("SELECT id FROM consultations WHERE student_id=? AND date>=?",
                new String[]{String.valueOf(userId), start});
        if (c.getCount() == 0) {
            new AlertDialog.Builder(this)
                    .setTitle("Warning")
                    .setMessage("You have no consultation record this semester.")
                    .setPositiveButton("Create Now", (d, w) -> openAdd())
                    .setNegativeButton("Later", null)
                    .show();
        }
        c.close();
    }
}