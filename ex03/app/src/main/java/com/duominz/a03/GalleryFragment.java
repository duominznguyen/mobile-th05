package com.duominz.a03;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;
import java.util.List;

public class GalleryFragment extends Fragment {

    private static final String ARG_TITLE = "title";
    private String title;

    public static GalleryFragment newInstance(String title) {
        GalleryFragment fragment = new GalleryFragment();
        Bundle args = new Bundle();
        args.putString(ARG_TITLE, title);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            title = getArguments().getString(ARG_TITLE);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_gallery, container, false);

        TextView textViewTitle = view.findViewById(R.id.textViewTitle);
        ListView listView = view.findViewById(R.id.listView);

        textViewTitle.setText(title + " HERE");

        List<String> items = new ArrayList<>();
        String itemPrefix = title.substring(0, title.length() - 1); // Photos -> Photo
        if (title.equals("PHOTOS")) itemPrefix = "Photo";
        else if (title.equals("MUSIC")) itemPrefix = "Music";
        else if (title.equals("VIDEOS")) itemPrefix = "Video";

        for (int i = 1; i <= 3; i++) {
            items.add(itemPrefix + " " + i);
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_list_item_1, items);
        listView.setAdapter(adapter);

        return view;
    }
}
