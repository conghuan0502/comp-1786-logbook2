package com.example.logbooktask2;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements TaskAdapter.OnTaskClickListener {

    private RecyclerView recyclerView;
    private TaskAdapter taskAdapter;
    private List<Task> taskList;
    private FloatingActionButton fabAddTask;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupRecyclerView();
        setupClickListeners();

        // Add some sample tasks
        addSampleTasks();
    }

    private void initViews() {
        recyclerView = findViewById(R.id.recyclerView);
        fabAddTask = findViewById(R.id.fabAddTask);
        taskList = new ArrayList<>();
    }

    private void setupRecyclerView() {
        taskAdapter = new TaskAdapter(taskList, this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(taskAdapter);
    }

    private void setupClickListeners() {
        fabAddTask.setOnClickListener(v -> showAddTaskDialog());
    }

    private void addSampleTasks() {
        taskList.add(new Task("Buy groceries"));
        taskList.add(new Task("Complete project report"));
        taskList.add(new Task("Call dentist"));
        taskAdapter.notifyDataSetChanged();
    }

    private void showAddTaskDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Add New Task");

        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_task, null);
        EditText editTaskName = dialogView.findViewById(R.id.editTaskName);

        builder.setView(dialogView);
        builder.setPositiveButton("Add", (dialog, which) -> {
            String taskName = editTaskName.getText().toString().trim();
            if (!taskName.isEmpty()) {
                addTask(taskName);
            } else {
                Toast.makeText(this, "Please enter a task name", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Cancel", null);

        AlertDialog dialog = builder.create();
        dialog.show();
    }

    private void showEditTaskDialog(int position) {
        Task task = taskList.get(position);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Edit Task");

        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_task, null);
        EditText editTaskName = dialogView.findViewById(R.id.editTaskName);
        editTaskName.setText(task.getName());

        builder.setView(dialogView);
        builder.setPositiveButton("Save", (dialog, which) -> {
            String taskName = editTaskName.getText().toString().trim();
            if (!taskName.isEmpty()) {
                editTask(position, taskName);
            } else {
                Toast.makeText(this, "Please enter a task name", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Cancel", null);

        AlertDialog dialog = builder.create();
        dialog.show();
    }

    private void showDeleteConfirmationDialog(int position) {
        Task task = taskList.get(position);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Delete Task");
        builder.setMessage("Are you sure you want to delete \"" + task.getName() + "\"?");

        builder.setPositiveButton("Delete", (dialog, which) -> deleteTask(position));
        builder.setNegativeButton("Cancel", null);

        AlertDialog dialog = builder.create();
        dialog.show();
    }

    private void addTask(String taskName) {
        Task newTask = new Task(taskName);
        taskList.add(newTask);
        taskAdapter.notifyItemInserted(taskList.size() - 1);
        Toast.makeText(this, "Task added successfully", Toast.LENGTH_SHORT).show();
    }

    private void editTask(int position, String newTaskName) {
        Task task = taskList.get(position);
        task.setName(newTaskName);
        taskAdapter.notifyItemChanged(position);
        Toast.makeText(this, "Task updated successfully", Toast.LENGTH_SHORT).show();
    }

    private void deleteTask(int position) {
        taskList.remove(position);
        taskAdapter.notifyItemRemoved(position);
        Toast.makeText(this, "Task deleted successfully", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onTaskClick(int position) {
        // Show options dialog for edit/delete
        showTaskOptionsDialog(position);
    }

    private void showTaskOptionsDialog(int position) {
        Task task = taskList.get(position);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(task.getName());

        String[] options = {"Edit", "Delete"};
        builder.setItems(options, (dialog, which) -> {
            switch (which) {
                case 0: // Edit
                    showEditTaskDialog(position);
                    break;
                case 1: // Delete
                    showDeleteConfirmationDialog(position);
                    break;
            }
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }
}