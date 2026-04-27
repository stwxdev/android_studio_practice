package com.example.myapplication.todo_app;

import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.databinding.TaskLayoutBinding;
import com.example.myapplication.todo_app.models.TaskModel;

import java.util.List;

public class TasksListAdapter extends RecyclerView.Adapter<TasksListAdapter.TaskViewHolder> {

    public interface TaskClickListener {
        void onTaskClick(TaskModel task);
        void onTaskToggle(TaskModel task, boolean completed);
    }

    private List<TaskModel> tasks;
    private final TaskClickListener listener;

    public TasksListAdapter(List<TaskModel> tasks, TaskClickListener listener) {
        this.tasks = tasks;
        this.listener = listener;
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new TaskViewHolder(
                TaskLayoutBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        );
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int pos) {
        holder.bind(tasks.get(pos));
    }

    @Override
    public int getItemCount() {
        return tasks != null ? tasks.size() : 0;
    }

    public void setTasks(List<TaskModel> tasks) {
        this.tasks = tasks;
        notifyDataSetChanged();
    }

    class TaskViewHolder extends RecyclerView.ViewHolder {
        private final TaskLayoutBinding binding;

        public TaskViewHolder(@NonNull TaskLayoutBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(TaskModel task) {
            binding.taskName.setText(task.getTitle());

            List<com.example.myapplication.todo_app.models.SubtaskModel> subtasks = task.getSubtasks();
            if (subtasks != null && !subtasks.isEmpty()) {
                binding.tvSubtasks.setText(task.countCompletedSubtasks() + "/" + subtasks.size());
            } else {
                binding.tvSubtasks.setText("");
            }

            // prevent the listener from firing during bind
            binding.btnTaskStatus.setOnCheckedChangeListener(null);
            binding.btnTaskStatus.setChecked(task.isCompleted());

            applyCompletedStyle(task.isCompleted());

            binding.btnTaskStatus.setOnCheckedChangeListener((btn, checked) -> {
                applyCompletedStyle(checked);
                listener.onTaskToggle(task, checked);
            });

            binding.getRoot().setOnClickListener(v -> listener.onTaskClick(task));
        }

        private void applyCompletedStyle(boolean completed) {
            if (completed) {
                binding.taskName.setPaintFlags(
                        binding.taskName.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
                binding.taskName.setAlpha(0.5f);
            } else {
                binding.taskName.setPaintFlags(
                        binding.taskName.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
                binding.taskName.setAlpha(1f);
            }
        }
    }
}
