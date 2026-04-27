package com.example.myapplication.todo_app;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.result.ActivityResultLauncher;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.databinding.ActivityLoginBinding;
import com.firebase.ui.auth.AuthUI;
import com.firebase.ui.auth.FirebaseAuthUIActivityResultContract;
import com.firebase.ui.auth.IdpResponse;
import com.google.firebase.auth.FirebaseAuth;

import java.util.Arrays;

public class LoginActivity extends AppCompatActivity {

    private final ActivityResultLauncher<Intent> signInLauncher = registerForActivityResult(
            new FirebaseAuthUIActivityResultContract(),
            result -> {
                IdpResponse response = result.getIdpResponse();
                if (result.getResultCode() == RESULT_OK) {
                    Log.i("LoginActivity", "User logged in");
                    gotoMainScreen();
                } else {
                    if (response != null) {
                        Log.w("LoginActivity", "Sign in failed: " + response.getError().getErrorCode());
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityLoginBinding binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        FirebaseAuth auth = FirebaseAuth.getInstance();
        if (auth.getCurrentUser() != null) {
            gotoMainScreen();
            return;
        }

        binding.btnLoginGoogle.setOnClickListener(v ->
                startSignIn(new AuthUI.IdpConfig.GoogleBuilder().build()));

        binding.btnLoginWithEmail.setOnClickListener(v ->
                startSignIn(new AuthUI.IdpConfig.EmailBuilder().build()));
    }

    private void startSignIn(AuthUI.IdpConfig provider) {
        Intent signInIntent = AuthUI.getInstance()
                .createSignInIntentBuilder()
                .setAvailableProviders(Arrays.asList(provider))
                .build();
        signInLauncher.launch(signInIntent);
    }

    private void gotoMainScreen() {
        startActivity(new Intent(this, TodoActivity.class));
        finish();
    }
}
