package com.example.spendwise;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ExpenseAdapter extends RecyclerView.Adapter<ExpenseAdapter.ViewHolder> {

    private List<Expense> expenseList;
    private OnItemLongClickListener longClickListener;

    public interface OnItemLongClickListener {
        void onItemLongClick(int position);
    }

    public ExpenseAdapter(List<Expense> expenseList) {
        this.expenseList = expenseList;
    }

    public ExpenseAdapter(List<Expense> expenseList, OnItemLongClickListener listener) {
        this.expenseList = expenseList;
        this.longClickListener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_expense, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Expense expense = expenseList.get(position);
        holder.tvItemCategoryNote.setText(expense.getCategory() + " - " + expense.getNote());
        holder.tvItemAmount.setText("Rs. " + expense.getAmount());
        holder.tvItemDate.setText(expense.getDate());

        holder.itemView.setOnLongClickListener(v -> {
            if (longClickListener != null) {
                longClickListener.onItemLongClick(holder.getAdapterPosition());
            }
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return expenseList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvItemCategoryNote, tvItemAmount, tvItemDate;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvItemCategoryNote = itemView.findViewById(R.id.tvItemCategoryNote);
            tvItemAmount = itemView.findViewById(R.id.tvItemAmount);
            tvItemDate = itemView.findViewById(R.id.tvItemDate);
        }
    }
}