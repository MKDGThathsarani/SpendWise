package com.example.spendwise;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class ProfileActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        TextView tvTotalExpenses = findViewById(R.id.tvTotalExpenses);
        TextView tvTotalRecords = findViewById(R.id.tvTotalRecords);
        Button btnBack = findViewById(R.id.btnBack);

        DatabaseHelper dbHelper = new DatabaseHelper(this);
        List<Expense> list = dbHelper.getAllExpenses();
        double total = dbHelper.getTotal();

        tvTotalExpenses.setText("Total Expenses: Rs. " + total);
        tvTotalRecords.setText("Total Records: " + list.size());

        btnBack.setOnClickListener(v -> finish());
    }
}