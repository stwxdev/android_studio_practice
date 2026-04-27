package com.example.myapplication.todo_app;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import com.example.myapplication.R;
import com.example.myapplication.databinding.FragmentItemInfoBinding;
import com.example.myapplication.todo_app.models.SubtaskModel;
import com.example.myapplication.todo_app.models.TaskModel;
import com.example.myapplication.todo_app.models.TasksViewModel;

import java.util.ArrayList;
import java.util.List;

public class ItemInfoFragment extends Fragment {

    FragmentItemInfoBinding binding;
    private TasksViewModel viewModel;
    private String taskId;
    private SubtasksListAdapter subtasksAdapter;

    public ItemInfoFragment() {}

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentItemInfoBinding.inflate(inflater, container, false);
        viewModel = new ViewModelProvider(requireActivity()).get(TasksViewModel.class);

        if (getArguments() != null) {
            taskId = getArguments().getString("taskId", "");
        }

        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        subtasksAdapter = new SubtasksListAdapter(new ArrayList<>());
        binding.subtasksList.setAdapter(subtasksAdapter);

        viewModel.getTasks().observe(getViewLifecycleOwner(), tasks -> {
            TaskModel task = viewModel.findTask(taskId);
            if (task != null) bindTask(task);
        });

        TaskModel task = viewModel.findTask(taskId);
        if (task != null) bindTask(task);
    }

    private void bindTask(TaskModel task) {
        binding.tvTaskName.setText(task.getTitle());

        String desc = task.getDescription();
        if (desc != null && !desc.isEmpty()) {
            binding.tvDescription.setText(desc);
            binding.tvDescription.setVisibility(View.VISIBLE);
        } else {
            binding.tvDescription.setVisibility(View.GONE);
        }

        List<SubtaskModel> subtasks = task.getSubtasks();
        if (subtasks != null && !subtasks.isEmpty()) {
            int total = subtasks.size();
            int done = task.countCompletedSubtasks();
            int percent = (int) ((done / (float) total) * 100);

            binding.tvProgressLabel.setText(done + "/" + total);
            binding.progressBar.setProgress(percent);
            binding.layoutProgress.setVisibility(View.VISIBLE);
            binding.tvNoSubtasks.setVisibility(View.GONE);

            subtasksAdapter.setSubtasks(subtasks);
            subtasksAdapter.setToggleListener((position, checked) -> {
                subtasks.get(position).setCompleted(checked);
                int newDone = task.countCompletedSubtasks();
                int newPercent = (int) ((newDone / (float) total) * 100);
                binding.tvProgressLabel.setText(newDone + "/" + total);
                binding.progressBar.setProgress(newPercent);
                viewModel.updateSubtasks(task.getFirestoreId(), subtasks);
            });
        } else {
            binding.layoutProgress.setVisibility(View.GONE);
            binding.tvNoSubtasks.setVisibility(View.VISIBLE);
        }

        updateDoneButton(task.isCompleted());

        binding.tvCompletedBadge.setVisibility(task.isCompleted() ? View.VISIBLE : View.GONE);

        binding.btnMarkDone.setOnClickListener(v -> {
            boolean newState = !task.isCompleted();
            viewModel.setTaskCompleted(task.getFirestoreId(), newState);
        });

        binding.btnDelete.setOnClickListener(v -> {
            viewModel.deleteTask(task.getFirestoreId());
            Navigation.findNavController(binding.getRoot())
                    .navigate(R.id.action_itemInfoFragment_to_homeFragment2);
        });
    }

    private void updateDoneButton(boolean completed) {
        binding.btnMarkDone.setText(completed
                ? getString(R.string.btn_mark_undone)
                : getString(R.string.btn_mark_done));
        binding.btnMarkDone.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(completed ? 0xFF888888 : 0xFF4CAF50));
        binding.tvCompletedBadge.setVisibility(completed ? View.VISIBLE : View.GONE);
    }
}
