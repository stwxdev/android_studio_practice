package com.example.myapplication.todo_app;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import com.example.myapplication.R;
import com.example.myapplication.databinding.FragmentCreateItemBinding;
import com.example.myapplication.todo_app.models.SubtaskModel;
import com.example.myapplication.todo_app.models.TaskModel;
import com.example.myapplication.todo_app.models.TasksViewModel;
import com.google.android.material.chip.Chip;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class CreateItemFragment extends Fragment {

    FragmentCreateItemBinding binding;
    private TasksViewModel viewModel;
    private final List<String> pendingSubtasks = new ArrayList<>();

    ActivityResultLauncher<PickVisualMediaRequest> pickMedia =
            registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), uri -> {
                if (uri != null) {
                    binding.ivSelectedPhoto.setImageURI(uri);
                    binding.ivSelectedPhoto.setVisibility(View.VISIBLE);
                }
            });

    public CreateItemFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentCreateItemBinding.inflate(inflater, container, false);
        viewModel = new ViewModelProvider(requireActivity()).get(TasksViewModel.class);

        binding.btnAddImage.setOnClickListener(v ->
                pickMedia.launch(new PickVisualMediaRequest.Builder()
                        .setMediaType(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE)
                        .build()));

        binding.btnAddSubtask.setOnClickListener(v -> addSubtask());

        binding.etSubtask.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                addSubtask();
                return true;
            }
            return false;
        });

        binding.btnCreate.setOnClickListener(v -> createTask());

        return binding.getRoot();
    }

    private void addSubtask() {
        String name = binding.etSubtask.getText().toString().trim();
        if (name.isEmpty()) return;

        pendingSubtasks.add(name);
        addChip(name);
        binding.etSubtask.setText("");
        binding.etSubtask.requestFocus();
    }

    private void addChip(String name) {
        Chip chip = new Chip(requireContext());
        chip.setText(name);
        chip.setCloseIconVisible(true);
        chip.setOnCloseIconClickListener(v -> {
            pendingSubtasks.remove(name);
            binding.chipGroupSubtasks.removeView(chip);
        });
        binding.chipGroupSubtasks.addView(chip);
    }

    private void createTask() {
        String title = binding.etTaskTitle.getText().toString().trim();
        if (title.isEmpty()) {
            Toast.makeText(getContext(), "Title must not be empty", Toast.LENGTH_SHORT).show();
            return;
        }

        List<SubtaskModel> subtasks = new ArrayList<>();
        for (String name : pendingSubtasks) {
            subtasks.add(new SubtaskModel(name, false));
        }

        TaskModel task = new TaskModel();
        task.setId(UUID.randomUUID().toString());
        task.setTitle(title);
        task.setDescription(binding.etDescription.getText().toString().trim());
        task.setCompleted(false);
        task.setSubtasks(subtasks);

        viewModel.addTask(task);

        Navigation.findNavController(binding.getRoot())
                .navigate(R.id.action_createItemFragment_to_homeFragment);
    }
}
