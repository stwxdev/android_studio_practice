package com.example.myapplication.todo_app.models;

import com.google.firebase.firestore.Exclude;

import java.time.LocalDate;
import java.util.List;

public class TaskModel {
    private String id;
    private String title;
    private String description;
    private boolean completed;
    private List<SubtaskModel> subtasks;
    @Exclude
    private LocalDate reminder;
    private String remindAt;
    @Exclude
    private String firestoreId;

    public TaskModel() {}

    public TaskModel(String id, String title, String description, boolean completed, List<SubtaskModel> subtasks, LocalDate reminder, String remindAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.completed = completed;
        this.subtasks = subtasks;
        this.reminder = reminder;
        this.remindAt = remindAt;
    }

    public int countCompletedSubtasks() {
        if (subtasks == null) return 0;
        int count = 0;
        for (SubtaskModel subtask : subtasks) {
            if (subtask.isCompleted()) count++;
        }
        return count;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public List<SubtaskModel> getSubtasks() {
        return subtasks;
    }

    public void setSubtasks(List<SubtaskModel> subtasks) {
        this.subtasks = subtasks;
    }

    public LocalDate getReminder() {
        return reminder;
    }

    public void setReminder(LocalDate reminder) {
        this.reminder = reminder;
    }

    public String getRemindAt() {
        return remindAt;
    }

    public void setRemindAt(String remindAt) {
        this.remindAt = remindAt;
    }

    @Exclude
    public String getFirestoreId() {
        return firestoreId;
    }

    @Exclude
    public void setFirestoreId(String firestoreId) {
        this.firestoreId = firestoreId;
    }
}
