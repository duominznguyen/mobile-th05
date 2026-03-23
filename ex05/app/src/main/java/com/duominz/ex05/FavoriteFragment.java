package com.duominz.ex05;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.List;

public class FavoriteFragment extends Fragment {
    private ListView lvWords;
    private DictionaryDatabaseHelper dbHelper;
    private List<Word> wordList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_list, container, false);
        lvWords = view.findViewById(R.id.lvWords);
        dbHelper = new DictionaryDatabaseHelper(getContext());
        updateList();
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        updateList();
    }

    private void updateList() {
        wordList = dbHelper.getFavorites();
        ArrayAdapter<Word> adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_list_item_1, wordList);
        lvWords.setAdapter(adapter);
    }
}