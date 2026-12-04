package com.example.spendwise;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class EditExpenseActivity extends AppCompatActivity {

    EditText etAmount, etNote, etDate;
    Spinner spCategory;
    Button btnUpdate, btnDelete;
    DatabaseHelper db;
    int expenseId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_expense);

        etAmount = findViewById(R.id.etEditAmount);
        etNote = findViewById(R.id.etEditNote);
        etDate = findViewById(R.id.etEditDate);
        spCategory = findViewById(R.id.spEditCategory);
        btnUpdate = findViewById(R.id.btnUpdateEdit);
        btnDelete = findViewById(R.id.btnDeleteEdit);

        db = new DatabaseHelper(this);

        // Spinner eka hadana eka
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,
                new String[]{"Food", "Transport", "Bills"});
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spCategory.setAdapter(adapter);

        // Dashboard / Main eken ena data ganna
        expenseId = getIntent().getIntExtra("id", -1);
        double amount = getIntent().getDoubleExtra("amount", 0);
        String category = getIntent().getStringExtra("category");
        String note = getIntent().getStringExtra("note");
        String date = getIntent().getStringExtra("date");

        etAmount.setText(String.valueOf(amount));
        etNote.setText(note);
        etDate.setText(date);
        if (category != null) {
            int pos = adapter.getPosition(category);
            spCategory.setSelection(pos);
        }

        // UPDATE button
        btnUpdate.setOnClickListener(v -> {
            String amountStr = etAmount.getText().toString().trim();
            String noteStr = etNote.getText().toString().trim();
            String dateStr = etDate.getText().toString().trim();
            String catStr = spCategory.getSelectedItem().toString();

            if (amountStr.isEmpty()) {
                Toast.makeText(this, "Amount eka danna", Toast.LENGTH_SHORT).show();
                return;
            }
            double newAmount = Double.parseDouble(amountStr);
            boolean updated = db.updateExpense(expenseId, newAmount, catStr, noteStr, dateStr);
            if (updated) {
                Toast.makeText(this, "Updated!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Update failed", Toast.LENGTH_SHORT).show();
            }
        });

        // DELETE button
        btnDelete.setOnClickListener(v -> {
            db.deleteExpense(expenseId);
            Toast.makeText(this, "Deleted!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}