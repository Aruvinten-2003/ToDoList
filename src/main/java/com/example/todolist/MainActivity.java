package com.example.todolist;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView taskListView;
    FloatingActionButton btnAdd; // Updated to FloatingActionButton
    DatabaseHelper dbHelper;
    ArrayList<Task> taskList;
    TaskAdapter taskAdapter;

    private static final int REQUEST_ADD_TASK = 1;
    private static final int REQUEST_EDIT_TASK = 2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        taskListView = findViewById(R.id.taskListView);
        btnAdd = findViewById(R.id.btnAdd); // FloatingActionButton ID
        dbHelper = new DatabaseHelper(this);

        loadTasks();

        // Add new task
        btnAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddTaskActivity.class);
            startActivityForResult(intent, REQUEST_ADD_TASK);
        });

        // Edit task
        taskListView.setOnItemClickListener((adapterView, view, position, id) -> {
            Task selectedTask = taskList.get(position);
            Intent intent = new Intent(MainActivity.this, EditTaskActivity.class);
            intent.putExtra("taskId", selectedTask.getId());
            startActivityForResult(intent, REQUEST_EDIT_TASK);
        });

        // Delete task on long press
        taskListView.setOnItemLongClickListener((adapterView, view, position, id) -> {
            Task selectedTask = taskList.get(position);
            dbHelper.deleteTask(selectedTask.getId());
            loadTasks(); // refresh after delete
            return true;
        });
    }

    // Load tasks from database and set adapter
    private void loadTasks() {
        taskList = dbHelper.getAllTasks();
        taskAdapter = new TaskAdapter(this, taskList);
        taskListView.setAdapter(taskAdapter);
        taskAdapter.notifyDataSetChanged();
    }

    // Handle results from AddTaskActivity and EditTaskActivity
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            loadTasks();
        }
    }
}
