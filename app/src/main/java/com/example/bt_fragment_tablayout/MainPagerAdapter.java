package com.example.bt_fragment_tablayout;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class MainPagerAdapter extends FragmentStateAdapter {

    private final int totalPages = 5; // Số lượng trang cố định là 5

    public MainPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        // Tạo một FragmentPage mới cho mỗi trang
        return FragmentPage.newInstance(position);
    }

    @Override
    public int getItemCount() {
        return totalPages;
    }
}
