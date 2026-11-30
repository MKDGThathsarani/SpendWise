package com.example.spendwise;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;

public class DashboardActivity extends AppCompatActivity {

    TextView tvDashTotal, tvFoodTotal, tvTransportTotal, tvBillsTotal;
    Button btnViewExpenses;
    ImageView btnDashSearch, btnDashProfile;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        tvDashTotal = findViewById(R.id.tvDashTotal);
        tvFoodTotal = findViewById(R.id.tvFoodTotal);
        tvTransportTotal = findViewById(R.id.tvTransportTotal);
        tvBillsTotal = findViewById(R.id.tvBillsTotal);
        btnViewExpenses = findViewById(R.id.btnViewExpenses);
        btnDashSearch = findViewById(R.id.btnDashSearch);
        btnDashProfile = findViewById(R.id.btnDashProfile);
        dbHelper = new DatabaseHelper(this);

        loadDashboardData();

        // View All Expenses බොත්තම එබුවම MainActivity එකට යනවා
        btnViewExpenses.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, MainActivity.class);
            startActivity(intent);
        });

        // Dashboard එකේ තියෙන Search අයිකන් එක
        btnDashSearch.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, SearchActivity.class);
            startActivity(intent);
        });

        // Dashboard එකේ තියෙන Profile අයිකන් එක
        btnDashProfile.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, ProfileActivity.class);
            startActivity(intent);
        });
    }

    private void loadDashboardData() {
        List<Expense> expenseList = dbHelper.getAllExpenses();
        double total = 0, food = 0, transport = 0, bills = 0;

        for (Expense e : expenseList) {
            total += e.getAmount();
            if (e.getCategory().equals("Food")) food += e.getAmount();
            else if (e.getCategory().equals("Transport")) transport += e.getAmount();
            else if (e.getCategory().equals("Bills")) bills += e.getAmount();
        }

        tvDashTotal.setText("Rs. " + String.format("%.2f", total));
        tvFoodTotal.setText("Food Expenses: Rs. " + String.format("%.2f", food));
        tvTransportTotal.setText("Transport Expenses: Rs. " + String.format("%.2f", transport));
        tvBillsTotal.setText("Bills Expenses: Rs. " + String.format("%.2f", bills));
    }
}