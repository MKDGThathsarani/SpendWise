package com.example.spendwise;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AddExpenseActivity extends AppCompatActivity {

    // UI Elements
    EditText etAmount, etNote;
    RadioGroup radioGroupCategory;
    Button btnSave;

    // Database Helper
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_expense);

        // UI Elements හොයාගන්නවා
        etAmount = findViewById(R.id.etAmount);
        etNote = findViewById(R.id.etNote);
        radioGroupCategory = findViewById(R.id.radioGroupCategory);
        btnSave = findViewById(R.id.btnSave);

        // Database එක හදනවා
        dbHelper = new DatabaseHelper(this);

        // Save Button එක ඔබද්දී වෙන දේ
        btnSave.setOnClickListener(v -> {
            // Input කරන දේවල් ගන්නවා
            String amountStr = etAmount.getText().toString().trim();
            String note = etNote.getText().toString().trim();

            // Amount එක හිස්ද කියලා බලනවා
            if (amountStr.isEmpty()) {
                Toast.makeText(AddExpenseActivity.this, "Please enter an amount", Toast.LENGTH_SHORT).show();
                return;
            }

            // තෝරාගත්තු Category එක ගන්නවා
            int selectedId = radioGroupCategory.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(AddExpenseActivity.this, "Please select a category", Toast.LENGTH_SHORT).show();
                return;
            }
            RadioButton selectedRadioButton = findViewById(selectedId);
            String category = selectedRadioButton.getText().toString();

            // Amount එක double එකකට වෙනස් කරනවා
            double amount = Double.parseDouble(amountStr);

            // Date eka hadanawa
            String date = new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(new Date());

            // Database එකට Save කරනවා
            dbHelper.addExpense(amount, category, note, date);

            // සාර්ථක පණිවිඩයක් පෙන්නනවා
            Toast.makeText(AddExpenseActivity.this, "Expense Saved!", Toast.LENGTH_SHORT).show();

            // ආපහු Main තිරයට යනවා
            finish();
        });
    }
}