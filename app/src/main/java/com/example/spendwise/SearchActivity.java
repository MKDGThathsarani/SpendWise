package com.example.spendwise;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class SearchActivity extends AppCompatActivity {

    EditText etSearch;
    RecyclerView rvSearchResults;
    ImageView btnBack;
    TextView tvResultCount, tvEmpty;
    ExpenseAdapter adapter;
    DatabaseHelper dbHelper;
    List<Expense> expenseList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        etSearch = findViewById(R.id.etSearch);
        rvSearchResults = findViewById(R.id.rvSearchResults);
        btnBack = findViewById(R.id.btnBack);
        tvResultCount = findViewById(R.id.tvResultCount);
        tvEmpty = findViewById(R.id.tvEmpty);
        dbHelper = new DatabaseHelper(this);

        rvSearchResults.setLayoutManager(new LinearLayoutManager(this));

        // Aluth Adapter - Click = Edit, Long Press = mokuth na
        adapter = new ExpenseAdapter(expenseList, new ExpenseAdapter.OnItemClickListener() {
            @Override
            public void onEditClick(int position) {
                Expense e = expenseList.get(position);
                Intent intent = new Intent(SearchActivity.this, EditExpenseActivity.class);
                intent.putExtra("id", e.getId());
                intent.putExtra("amount", e.getAmount());
                intent.putExtra("category", e.getCategory());
                intent.putExtra("note", e.getNote());
                intent.putExtra("date", e.getDate());
                startActivity(intent);
            }

            @Override
            public void onDeleteClick(int position) {
                // Search eke Long Press karama mokuth karanna epa
            }
        });
        rvSearchResults.setAdapter(adapter);

        loadData("");

        btnBack.setOnClickListener(v -> finish());

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                loadData(s.toString());
            }
            @Override public void afterTextChanged(Editable s) {}
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Edit karala aye Search ekata awama aluth data pennanna
        loadData(etSearch.getText().toString());
    }

    private void loadData(String query) {
        expenseList.clear();
        expenseList.addAll(dbHelper.searchExpenses(query));
        adapter.notifyDataSetChanged();

        // His da nadda kiyala pennanawa
        if (expenseList.isEmpty()) {
            rvSearchResults.setVisibility(View.GONE);
            tvEmpty.setVisibility(View.VISIBLE);
            tvEmpty.setText("No expenses found for \"" + query + "\"");
            tvResultCount.setText("Found: 0");
        } else {
            rvSearchResults.setVisibility(View.VISIBLE);
            tvEmpty.setVisibility(View.GONE);
            if (query == null || query.trim().isEmpty()) {
                tvResultCount.setText("All Expenses - Found: " + expenseList.size());
            } else {
                tvResultCount.setText("Found: " + expenseList.size() + " for \"" + query + "\"");
            }
        }
    }
}