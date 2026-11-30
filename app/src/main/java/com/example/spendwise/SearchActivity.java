package com.example.spendwise;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.List;

public class SearchActivity extends AppCompatActivity {

    EditText etSearch;
    RecyclerView recyclerViewSearch;
    DatabaseHelper dbHelper;
    ExpenseAdapter adapter;
    List<Expense> allExpenses;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        etSearch = findViewById(R.id.etSearch);
        recyclerViewSearch = findViewById(R.id.recyclerViewSearch);
        dbHelper = new DatabaseHelper(this);

        allExpenses = dbHelper.getAllExpenses();
        adapter = new ExpenseAdapter(allExpenses, expense -> {});
        recyclerViewSearch.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewSearch.setAdapter(adapter);

        // Search කරද්දී ලැයිස්තුව Filter වෙනවා
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filter(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void filter(String text) {
        List<Expense> filteredList = new ArrayList<>();
        for (Expense item : allExpenses) {
            if (item.getCategory().toLowerCase().contains(text.toLowerCase()) ||
                    item.getNote().toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(item);
            }
        }
        adapter = new ExpenseAdapter(filteredList, expense -> {});
        recyclerViewSearch.setAdapter(adapter);
    }
}