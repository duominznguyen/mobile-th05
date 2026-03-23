package com.duominz.ex04;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.duominz.ex04.R;

import java.util.ArrayList;

public class HistoryFragment extends Fragment {

    private ListView lvHistory;
    private ArrayList<String> historyList;
    private ArrayAdapter<String> adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_history, container, false);
        lvHistory = view.findViewById(R.id.lvHistory);

        if (historyList == null) {
            historyList = new ArrayList<>();
        }

        adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_list_item_1, historyList);
        lvHistory.setAdapter(adapter);

        return view;
    }

    public void addHistory(String entry) {
        if (historyList == null) {
            historyList = new ArrayList<>();
        }
        historyList.add(0, entry); // Add to top
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }
}