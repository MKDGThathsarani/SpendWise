package com.example.spendwise;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    FloatingActionButton fabAddExpense;
    TextView tvTotalAmount;
    ImageView ivSearch, ivProfile;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        fabAddExpense = findViewById(R.id.fabAddExpense);
        tvTotalAmount = findViewById(R.id.tvTotalAmount);
        ivSearch = findViewById(R.id.ivSearch);
        ivProfile = findViewById(R.id.ivProfile);
        dbHelper = new DatabaseHelper(this);

        fabAddExpense.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddExpenseActivity.class);
            startActivity(intent);
        });

        ivSearch.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, SearchActivity.class));
        });

        ivProfile.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, ProfileActivity.class));
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadExpenses();
    }

    private void loadExpenses() {
        List<Expense> expenseList = dbHelper.getAllExpenses();

        ExpenseAdapter adapter = new ExpenseAdapter(expenseList, new ExpenseAdapter.OnItemClickListener() {
            @Override
            public void onEditClick(int position) {
                Expense e = expenseList.get(position);
                Intent intent = new Intent(MainActivity.this, EditExpenseActivity.class);
                intent.putExtra("id", e.getId());
                intent.putExtra("amount", e.getAmount());
                intent.putExtra("category", e.getCategory());
                intent.putExtra("note", e.getNote());
                intent.putExtra("date", e.getDate());
                startActivity(intent);
            }

            @Override
            public void onDeleteClick(int position) {
                showDeleteDialog(expenseList.get(position));
            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        double total = 0;
        for (Expense e : expenseList) {
            total += e.getAmount();
        }
        tvTotalAmount.setText("Rs. " + String.format("%.2f", total));
    }

    private void showDeleteDialog(Expense expense) {
        new AlertDialog.Builder(this)
                .setTitle("Delete Expense")
                .setMessage("Are you sure you want to delete this expense?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    dbHelper.deleteExpense(expense.getId());
                    loadExpenses();
                    Toast.makeText(this, "Deleted successfully", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("No", null)
                .show();
    }
}