package com.example.todolist;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Arrays;

public class AddTaskActivity extends AppCompatActivity {
    EditText edtTitle, edtDesc, edtCategory;
    Spinner spinnerStatus;
    Button btnSave;
    DatabaseHelper dbHelper;
    int taskId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        edtTitle = findViewById(R.id.edtTitle);
        edtDesc = findViewById(R.id.edtDesc);
        edtCategory = findViewById(R.id.edtCategory);
        spinnerStatus = findViewById(R.id.spinnerStatus);
        btnSave = findViewById(R.id.btnSave);
        dbHelper = new DatabaseHelper(this);

        String[] statuses = {"Pending", "In Progress", "Completed"};
        ArrayAdapter<String> statusAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, statuses);
        spinnerStatus.setAdapter(statusAdapter);

        taskId = getIntent().getIntExtra("taskId", -1);
        if (taskId != -1) {
            for (Task t : dbHelper.getAllTasks()) {
                if (t.getId() == taskId) {
                    edtTitle.setText(t.getTitle());
                    edtDesc.setText(t.getDescription());
                    edtCategory.setText(t.getCategory());
                    spinnerStatus.setSelection(Arrays.asList(statuses).indexOf(t.getStatus()));
                    break;
                }
            }
        }

        btnSave.setOnClickListener(v -> {
            String title = edtTitle.getText().toString();
            String desc = edtDesc.getText().toString();
            String category = edtCategory.getText().toString();
            String status = spinnerStatus.getSelectedItem().toString();

            Task task = new Task(taskId, title, desc, category, status);
            if (taskId == -1)
                dbHelper.insertTask(task);
            else
                dbHelper.updateTask(task);

            setResult(RESULT_OK);
            finish();
        });
    }
}
