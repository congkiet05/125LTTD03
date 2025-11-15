package com.example.bt_fragment_tablayout;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class RecyclerViewAdapter extends RecyclerView.Adapter<RecyclerViewAdapter.ViewHolder> {

    private final List<String> dataList;
    private final int pageIndex; // Chỉ số trang để tùy chỉnh nội dung

    /**
     * Constructor cho Adapter
     * @param dataList Danh sách dữ liệu (chuỗi)
     * @param pageIndex Chỉ số của trang (fragment) đang chứa RecyclerView này
     */
    public RecyclerViewAdapter(List<String> dataList, int pageIndex) {
        this.dataList = dataList;
        this.pageIndex = pageIndex;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate layout cho từng mục
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String item = dataList.get(position);
        holder.titleTextView.setText(item);
        holder.subtitleTextView.setText("Đây là mô tả cho " + item + " (Chỉ số trang: " + (pageIndex + 1) + ")");
        // Có thể thay đổi màu hoặc kiểu dựa trên pageIndex nếu cần
    }

    @Override
    public int getItemCount() {
        return dataList.size();
    }

    // ViewHolder class
    public static class ViewHolder extends RecyclerView.ViewHolder {
        final TextView titleTextView;
        final TextView subtitleTextView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            titleTextView = itemView.findViewById(R.id.text_item_title);
            subtitleTextView = itemView.findViewById(R.id.text_item_subtitle);
        }
    }
}
