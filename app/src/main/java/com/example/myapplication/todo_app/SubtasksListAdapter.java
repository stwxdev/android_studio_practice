package com.example.myapplication.todo_app;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.databinding.SubtaskLayoutBinding;
import com.example.myapplication.todo_app.models.SubtaskModel;

import java.util.List;

public class SubtasksListAdapter extends RecyclerView.Adapter<SubtasksListAdapter.SubtaskViewHolder> {

    public interface SubtaskToggleListener {
        void onToggle(int position, boolean completed);
    }

    private List<SubtaskModel> subtasks;
    private SubtaskToggleListener listener;

    public SubtasksListAdapter(List<SubtaskModel> subtasks) {
        this.subtasks = subtasks;
    }

    public void setToggleListener(SubtaskToggleListener listener) {
        this.listener = listener;
    }

    public void setSubtasks(List<SubtaskModel> subtasks) {
        this.subtasks = subtasks;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public SubtaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new SubtaskViewHolder(
                SubtaskLayoutBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        );
    }

    @Override
    public void onBindViewHolder(@NonNull SubtaskViewHolder holder, int pos) {
        holder.bind(subtasks.get(pos), pos);
    }

    @Override
    public int getItemCount() {
        return subtasks != null ? subtasks.size() : 0;
    }

    class SubtaskViewHolder extends RecyclerView.ViewHolder {
        private final SubtaskLayoutBinding binding;

        public SubtaskViewHolder(@NonNull SubtaskLayoutBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(SubtaskModel s, int position) {
            binding.subtaskCheckbox.setOnCheckedChangeListener(null);
            binding.subtaskCheckbox.setText(s.getTitle());
            binding.subtaskCheckbox.setChecked(s.isCompleted());
            binding.subtaskCheckbox.setOnCheckedChangeListener((btn, checked) -> {
                s.setCompleted(checked);
                if (listener != null) listener.onToggle(position, checked);
            });
        }
    }
}
