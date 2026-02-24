package com.example.todolist;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class EditTaskActivity extends AppCompatActivity {

    EditText editTitle, editDesc, editCategory;
    Spinner editStatus;
    Button btnUpdate;
    DatabaseHelper dbHelper;
    int taskId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_task);

        editTitle = findViewById(R.id.editTitle);
        editDesc = findViewById(R.id.editDesc);
        editCategory = findViewById(R.id.editCategory);
        editStatus = findViewById(R.id.editStatus);
        btnUpdate = findViewById(R.id.btnUpdate);
        dbHelper = new DatabaseHelper(this);

        ArrayAdapter<String> statusAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Pending", "In Progress", "Completed"});
        editStatus.setAdapter(statusAdapter);

        taskId = getIntent().getIntExtra("taskId", -1);

        if (taskId != -1) {
            Task task = null;
            for (Task t : dbHelper.getAllTasks()) {
                if (t.getId() == taskId) {
                    task = t;
                    break;
                }
            }
            if (task != null) {
                editTitle.setText(task.getTitle());
                editDesc.setText(task.getDescription());
                editCategory.setText(task.getCategory());
                editStatus.setSelection(statusAdapter.getPosition(task.getStatus()));
            }
        }

        btnUpdate.setOnClickListener(v -> {
            String title = editTitle.getText().toString();
            String desc = editDesc.getText().toString();
            String category = editCategory.getText().toString();
            String status = editStatus.getSelectedItem().toString();

            Task updatedTask = new Task(taskId, title, desc, category, status);
            dbHelper.updateTask(updatedTask);

            setResult(RESULT_OK);
            finish();
        });
    }
}
