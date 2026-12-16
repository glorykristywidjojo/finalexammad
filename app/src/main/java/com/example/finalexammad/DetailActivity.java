package com.example.finalexammad;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    private SQLiteDatabase db;
    private EditText feedback;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
        db = new DbHelper(this).getWritableDatabase();
        TextView detail = findViewById(R.id.tvDetail);
        feedback = findViewById(R.id.etFeedback);
        Cursor c = db.rawQuery("SELECT date, topic, detail, feedback, status FROM consultations WHERE id=?",
                new String[]{String.valueOf(getIntent().getIntExtra("id", 0))});
        if (c.moveToFirst()) {
            detail.setText("Date: " + c.getString(0) + "\nTopic: " + c.getString(1) + "\nDetail: " + c.getString(2) + "\nStatus: " + c.getString(4));
            feedback.setText(c.getString(3));
        }
        c.close();
        findViewById(R.id.btnApprove).setOnClickListener(v -> save("Approved"));
        findViewById(R.id.btnReject).setOnClickListener(v -> save("Rejected"));
    }

    private void save(String status) {
        String text = feedback.getText().toString().trim();
        if (text.isEmpty()) {
            Toast.makeText(this, "Feedback is required", Toast.LENGTH_SHORT).show();
            return;
        }
        ContentValues values = new ContentValues();
        values.put("feedback", text);
        values.put("status", status);
        db.update("consultations", values, "id=?", new String[]{String.valueOf(getIntent().getIntExtra("id", 0))});
        Toast.makeText(this, "Saved: " + status, Toast.LENGTH_SHORT).show();
        finish();
    }
}