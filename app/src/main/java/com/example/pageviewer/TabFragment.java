package com.example.pageviewer;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import java.util.ArrayList;
import java.util.List;

public class TabFragment extends Fragment {

    public static final String ARG_LAYOUT_TYPE = "layout_type";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_recycler, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        RecyclerView recyclerView = view.findViewById(R.id.recycler_view);

        // 1. Tạo dữ liệu giả
        List<RecyclerItem> data = new ArrayList<>();
        for (int i = 1; i <= 20; i++) {
            data.add(new RecyclerItem("Dữ liệu số " + i));
        }

        // 2. Gán Adapter cho RecyclerView
        MyRecyclerAdapter adapter = new MyRecyclerAdapter(data);
        recyclerView.setAdapter(adapter);

        // 3. Thiết lập Layout Manager dựa trên tham số truyền vào
        if (getArguments() != null) {
            int layoutType = getArguments().getInt(ARG_LAYOUT_TYPE, 1);

            RecyclerView.LayoutManager layoutManager;

            switch (layoutType) {
                case 1: // Kiểu 1: Danh sách dọc (LinearLayoutManager)
                    layoutManager = new LinearLayoutManager(getContext());
                    break;
                case 2: // Kiểu 2: Dạng Lưới 2 cột (GridLayoutManager)
                    layoutManager = new GridLayoutManager(getContext(), 2);
                    break;
                case 3: // Kiểu 3: Dạng Lưới so le (StaggeredGridLayoutManager)
                    layoutManager = new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL);
                    // Để demo Staggered, bạn nên chỉnh item_recycler_row.xml có height là wrap_content
                    break;
                default:
                    layoutManager = new LinearLayoutManager(getContext());
            }
            recyclerView.setLayoutManager(layoutManager);
        }
    }

    // Phương thức tạo Fragment với tham số kiểu layout
    public static TabFragment newInstance(int layoutType) {
        TabFragment fragment = new TabFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_LAYOUT_TYPE, layoutType);
        fragment.setArguments(args);
        return fragment;
    }
}