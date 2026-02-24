package com.example.todolist;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.ArrayList;

public class TaskAdapter extends BaseAdapter {

    private final Context context;
    private final ArrayList<Task> taskList;

    public TaskAdapter(@NonNull Context context, @NonNull ArrayList<Task> taskList) {
        this.context = context;
        this.taskList = taskList;
    }

    @Override
    public int getCount() {
        return taskList.size();
    }

    @Override
    public Object getItem(int position) {
        return taskList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return taskList.get(position).getId(); // assuming Task has getId()
    }

    @Override
    public View getView(int position, @NonNull View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(context);
            convertView = inflater.inflate(R.layout.task_item, parent, false);
        }

        TextView title = convertView.findViewById(R.id.txtTitle);
        TextView status = convertView.findViewById(R.id.txtStatus);

        Task task = taskList.get(position);

        title.setText(task.getTitle());
        // Use string resource with placeholder for localization
        status.setText(context.getString(R.string.status_text, task.getStatus()));

        return convertView;
    }
}
