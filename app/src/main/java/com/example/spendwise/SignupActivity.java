package com.example.spendwise;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class SignupActivity extends AppCompatActivity {
    EditText etName, etEmail, etPass, etConfirm;
    Button btnSignup;
    TextView tvGoLogin;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);
        db = new DatabaseHelper(this);

        etName = findViewById(R.id.etSignupName);
        etEmail = findViewById(R.id.etSignupEmail);
        etPass = findViewById(R.id.etSignupPassword);
        etConfirm = findViewById(R.id.etSignupConfirm);
        btnSignup = findViewById(R.id.btnSignup);
        tvGoLogin = findViewById(R.id.tvGoLogin);

        btnSignup.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String pass = etPass.getText().toString().trim();
            String confirm = etConfirm.getText().toString().trim();

            if(name.isEmpty() || email.isEmpty() || pass.isEmpty()){
                Toast.makeText(this, "Okoma fill karanna", Toast.LENGTH_SHORT).show();
            } else if(!pass.equals(confirm)){
                Toast.makeText(this, "Password match wenne na", Toast.LENGTH_SHORT).show();
            } else if(db.addUser(name, email, pass)){
                Toast.makeText(this, "Account Created! Login wenna", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, LoginActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Me Email eka already thiyenawa", Toast.LENGTH_SHORT).show();
            }
        });

        tvGoLogin.setOnClickListener(v -> finish());
    }
}