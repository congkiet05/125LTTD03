package com.example.bt_fragment_tablayout;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link FragmentPage#newInstance} factory method to
 * create an instance of this fragment.
 */
public class FragmentPage extends Fragment {

    private static final String ARG_PAGE_INDEX = "page_index";
    private int pageIndex;

    public FragmentPage() {
        // Constructor rỗng bắt buộc
    }

    /**
     * Phương thức khởi tạo Fragment với chỉ số trang
     */
    public static FragmentPage newInstance(int pageIndex) {
        FragmentPage fragment = new FragmentPage();
        Bundle args = new Bundle();
        args.putInt(ARG_PAGE_INDEX, pageIndex);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            pageIndex = getArguments().getInt(ARG_PAGE_INDEX);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate layout cho fragment này
        View view = inflater.inflate(R.layout.fragment_page, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Chuẩn bị dữ liệu cho RecyclerView (10 mục cho mỗi trang)
        List<String> dataList = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            dataList.add("Trang " + (pageIndex + 1) + " - Mục số " + i);
        }

        // Thiết lập Adapter cho RecyclerView
        RecyclerViewAdapter adapter = new RecyclerViewAdapter(dataList, pageIndex);
        recyclerView.setAdapter(adapter);

        return view;
    }
}