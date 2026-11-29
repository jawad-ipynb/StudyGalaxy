package com.example.studygalaxy;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    // ====== PERSONALIZE THESE TWO LINES ======
    private static final String STUDENT_NAME = "Jawad Ahmad";
    private static final boolean ID_ENDS_EVEN = false;

    private final List<MissionItem> items = new ArrayList<>();
    private MissionAdapter adapter;
    private RecyclerView recyclerView;
    private TextView tvCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView tvCommander = findViewById(R.id.tvCommander);
        tvCount = findViewById(R.id.tvCount);
        EditText etNew = findViewById(R.id.etNewItem);
        MaterialButton btnAdd = findViewById(R.id.btnAdd);
        recyclerView = findViewById(R.id.recyclerView);

        tvCommander.setText("Commander " + STUDENT_NAME + " — Study Plan");

        loadData();

        adapter = new MissionAdapter(this, items);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
        updateCount();

        btnAdd.setOnClickListener(v -> {
            String text = etNew.getText().toString().trim();
            if (TextUtils.isEmpty(text)) {
                etNew.setError("Name your mission first!");
                return;
            }
            items.add(new MissionItem(text, "Added just now • Status: New", "NEW"));
            adapter.notifyItemInserted(items.size() - 1);
            recyclerView.scrollToPosition(items.size() - 1);
            etNew.setText("");
            updateCount();
        });
    }

    private void updateCount() {
        tvCount.setText(items.size() + (ID_ENDS_EVEN ? " courses in orbit" : " tasks on radar"));
    }

    private void loadData() {
        if (ID_ENDS_EVEN) {
            // Even digit -> Courses with Course Code + Credit Hours / Status
            items.add(new MissionItem("Mobile App Dev",        "CS-326 • Status: Ongoing",   "3 CH"));
            items.add(new MissionItem("Distributed Systems",   "CS-342 • Status: Ongoing",   "3 CH"));
            items.add(new MissionItem("Database Systems",      "CS-221 • Status: Completed", "4 CH"));
            items.add(new MissionItem("Artificial Intelligence","CS-351 • Status: Ongoing",  "3 CH"));
            items.add(new MissionItem("Software Engineering",  "CS-309 • Status: Upcoming",  "3 CH"));
            items.add(new MissionItem("Computer Networks",     "CS-312 • Status: Ongoing",   "3 CH"));
        } else {
            // Odd digit -> Tasks with Title + Priority
            items.add(new MissionItem("HZ: Finish Android Assignment 03", "Priority: High",   "HIGH"));
            items.add(new MissionItem("Revise Database Notes",        "Priority: Medium", "MED"));
            items.add(new MissionItem("Submit AI Report",             "Priority: High",   "HIGH"));
            items.add(new MissionItem("Read 'Clean Code' Ch. 3",      "Priority: Medium", "MED"));
            items.add(new MissionItem("Plan FYP Meeting",             "Priority: Low",    "LOW"));
            items.add(new MissionItem("Evening Walk & Reset",         "Priority: Low",    "LOW"));
        }
    }
}
