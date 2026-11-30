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

    // Long click interface
    public interface OnItemLongClickListener {
        void onItemLongClick(Expense expense);
    }

    // පළවෙනි Constructor එක (Delete කරන්න ඕන වෙනකොට පාවිච්චි කරන්නේ)
    public ExpenseAdapter(List<Expense> expenseList, OnItemLongClickListener longClickListener) {
        this.expenseList = expenseList;
        this.longClickListener = longClickListener;
    }

    // දෙවෙනි Constructor එක (Search එකේදී අල්ලන්නේ නැතුව පෙන්නන්න විතරක්)
    public ExpenseAdapter(List<Expense> expenseList) {
        this.expenseList = expenseList;
        this.longClickListener = null;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_expense, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Expense expense = expenseList.get(position);

        holder.tvItemCategoryNote.setText(expense.getCategory() + " - " + expense.getNote());
        holder.tvItemAmount.setText("Rs. " + String.format("%.2f", expense.getAmount()));
        holder.tvItemDate.setText("Today");

        // Long click එකක් තියෙනවා නම් විතරක් ඒක වැඩ කරන්න හදනවා
        if (longClickListener != null) {
            holder.itemView.setOnLongClickListener(v -> {
                longClickListener.onItemLongClick(expense);
                return true;
            });
        }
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