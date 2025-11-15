package com.example.pageviewer;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class PagerAdapter extends FragmentStateAdapter {

    private final int[] layoutTypes = {1, 2, 3}; // 1:Linear, 2:Grid, 3:Staggered

    public PagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        // Truyền kiểu Layout Manager tương ứng vào Fragment
        return TabFragment.newInstance(layoutTypes[position]);
    }

    @Override
    public int getItemCount() {
        return layoutTypes.length; // 3 tabs
    }
}