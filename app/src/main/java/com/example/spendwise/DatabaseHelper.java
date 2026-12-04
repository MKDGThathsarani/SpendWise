package com.example.spendwise;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "SpendWise.db";
    private static final int DATABASE_VERSION = 2;
    private static final String TABLE_NAME = "expenses";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_NAME +
                "(id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "amount REAL, " +
                "category TEXT, " +
                "note TEXT, " +
                "date TEXT)";
        db.execSQL(createTable);

        db.execSQL("CREATE TABLE users(id INTEGER PRIMARY KEY AUTOINCREMENT," +
                " name TEXT, email TEXT UNIQUE, password TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        db.execSQL("DROP TABLE IF EXISTS users");
        onCreate(db);
    }

    // --- USER METHODS - MEKA ONCREATE EKEN ELIYE ---

    public boolean addUser(String name, String email, String password){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("name", name);
        cv.put("email", email);
        cv.put("password", password);
        long result = db.insert("users", null, cv);
        return result != -1;
    }

    public boolean checkUser(String email, String password){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM users WHERE email=? AND password=?", new String[]{email, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    // Add expense
    public boolean addExpense(double amount, String category, String note, String date) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("amount", amount);
        values.put("category", category);
        values.put("note", note);
        values.put("date", date);
        long result = db.insert(TABLE_NAME, null, values);
        db.close();
        return result != -1;
    }

    public List<Expense> searchExpenses(String query) {
        List<Expense> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor;
        if (query == null || query.trim().isEmpty()) {
            cursor = db.rawQuery("SELECT * FROM expenses ORDER BY id DESC", null);
        } else {
            String q = "%" + query.trim() + "%";
            cursor = db.rawQuery(
                    "SELECT * FROM expenses WHERE category LIKE ? OR note LIKE ? ORDER BY id DESC",
                    new String[]{q, q});
        }
        if (cursor.moveToFirst()) {
            do {
                Expense e = new Expense();
                e.setId(cursor.getInt(0));
                e.setAmount(cursor.getDouble(1));
                e.setCategory(cursor.getString(2));
                e.setNote(cursor.getString(3));
                e.setDate(cursor.getString(4));
                list.add(e);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }

    public List<Expense> getAllExpenses() {
        return searchExpenses("");
    }

    public void deleteExpense(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NAME, "id=?", new String[]{String.valueOf(id)});
        db.close();
    }

    // Update / Edit
    public boolean updateExpense(int id, double amount, String category, String note, String date) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("amount", amount);
        values.put("category", category);
        values.put("note", note);
        values.put("date", date);
        int result = db.update(TABLE_NAME, values, "id=?", new String[]{String.valueOf(id)});
        db.close();
        return result > 0;
    }

    public double getTotal() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT SUM(amount) FROM " + TABLE_NAME, null);
        double total = 0;
        if (cursor.moveToFirst()) {
            total = cursor.getDouble(0);
        }
        cursor.close();
        db.close();
        return total;
    }
}