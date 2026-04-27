package com.example.myapplication.todo_app;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.myapplication.R;
import com.example.myapplication.databinding.FragmentHomeBinding;
import com.example.myapplication.todo_app.models.TaskModel;
import com.example.myapplication.todo_app.models.TasksViewModel;

public class HomeFragment extends Fragment {

    FragmentHomeBinding binding;

    public HomeFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(getLayoutInflater(), container, false);

        binding.fbCreate.setOnClickListener(v ->
                Navigation.findNavController(v).navigate(R.id.action_homeFragment_to_createItemFragment));

        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        TasksViewModel viewModel = new ViewModelProvider(requireActivity()).get(TasksViewModel.class);
        binding.setTasksViewModel(viewModel);
        binding.setLifecycleOwner(getViewLifecycleOwner());

        TasksListAdapter listAdapter = new TasksListAdapter(
                viewModel.getTasks().getValue(),
                new TasksListAdapter.TaskClickListener() {
                    @Override
                    public void onTaskClick(TaskModel task) {
                        Bundle args = new Bundle();
                        args.putString("taskId", task.getId());
                        Navigation.findNavController(view)
                                .navigate(R.id.action_homeFragment_to_itemInfoFragment, args);
                    }

                    @Override
                    public void onTaskToggle(TaskModel task, boolean completed) {
                        viewModel.setTaskCompleted(task.getFirestoreId(), completed);
                    }
                }
        );

        binding.tasksList.setAdapter(listAdapter);
        viewModel.getTasks().observe(getViewLifecycleOwner(), listAdapter::setTasks);
    }
}
