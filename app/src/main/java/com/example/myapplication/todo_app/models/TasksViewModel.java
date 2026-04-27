package com.example.myapplication.todo_app.models;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.ListenerRegistration;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TasksViewModel extends ViewModel {
    private static final String TAG = "TasksViewModel";

    private final MutableLiveData<List<TaskModel>> tasks = new MutableLiveData<>(new ArrayList<>());
    private final FirebaseFirestore db = FirebaseFirestore.getInstance();
    private final CollectionReference collection;
    private ListenerRegistration listenerRegistration;

    public TasksViewModel() {
        String userId = FirebaseAuth.getInstance().getCurrentUser().getUid();
        collection = db.collection("users/" + userId + "/tasks");
        listenForChanges();
    }

    private void listenForChanges() {
        listenerRegistration = collection.addSnapshotListener((snapshot, error) -> {
            if (error != null) {
                Log.w(TAG, "Firestore error", error);
                return;
            }
            if (snapshot != null) {
                List<TaskModel> remoteTasks = snapshot.getDocuments()
                        .stream()
                        .map(d -> {
                            TaskModel m = d.toObject(TaskModel.class);
                            if (m != null) m.setFirestoreId(d.getId());
                            return m;
                        })
                        .filter(m -> m != null)
                        .collect(Collectors.toList());
                tasks.setValue(remoteTasks);
            }
        });
    }

    public LiveData<List<TaskModel>> getTasks() {
        return tasks;
    }

    public TaskModel findTask(String taskId) {
        List<TaskModel> current = tasks.getValue();
        if (current == null) return null;
        return current.stream()
                .filter(t -> taskId.equals(t.getId()))
                .findFirst()
                .orElse(null);
    }

    public void addTask(TaskModel t) {
        collection.document(t.getId()).set(t)
                .addOnSuccessListener(v -> Log.i(TAG, "Task created: " + t.getId()))
                .addOnFailureListener(e -> Log.w(TAG, "Failed to create task", e));
    }

    public void setTaskCompleted(String firestoreId, boolean completed) {
        collection.document(firestoreId).update("completed", completed)
                .addOnFailureListener(e -> Log.w(TAG, "Failed to update completion", e));
    }

    public void deleteTask(String firestoreId) {
        collection.document(firestoreId).delete()
                .addOnFailureListener(e -> Log.w(TAG, "Failed to delete task", e));
    }

    public void updateSubtasks(String firestoreId, List<SubtaskModel> subtasks) {
        collection.document(firestoreId).update("subtasks", subtasks)
                .addOnFailureListener(e -> Log.w(TAG, "Failed to update subtasks", e));
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        if (listenerRegistration != null) {
            listenerRegistration.remove();
        }
    }
}
