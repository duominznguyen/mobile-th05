package com.duominz.ex05;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import java.util.List;

public class SearchFragment extends Fragment {
    private EditText etSearch;
    private ListView lvSearch;
    private DictionaryDatabaseHelper dbHelper;
    private ArrayAdapter<Word> adapter;
    private List<Word> wordList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_search, container, false);
        etSearch = view.findViewById(R.id.etSearch);
        lvSearch = view.findViewById(R.id.lvSearch);
        dbHelper = new DictionaryDatabaseHelper(getContext());

        updateList("");

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                updateList(s.toString());
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });

        lvSearch.setOnItemClickListener((parent, view1, position, id) -> {
            Word word = wordList.get(position);
            dbHelper.setHistory(word.getId(), true);
            showDefinition(word);
        });

        registerForContextMenu(lvSearch);

        return view;
    }

    private void updateList(String query) {
        wordList = dbHelper.searchWords(query);
        adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_list_item_1, wordList);
        lvSearch.setAdapter(adapter);
    }

    private void showDefinition(Word word) {
        new AlertDialog.Builder(getContext())
                .setTitle(word.getWord())
                .setMessage(word.getDefinition())
                .setPositiveButton("Favorite", (dialog, which) -> {
                    dbHelper.setFavorite(word.getId(), true);
                    Toast.makeText(getContext(), "Added to favorites", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Close", null)
                .show();
    }

    @Override
    public void onCreateContextMenu(@NonNull ContextMenu menu, @NonNull View v, @Nullable ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.setHeaderTitle("Options");
        menu.add(0, 1, 0, "Edit");
        menu.add(0, 2, 0, "Delete");
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        Word selectedWord = wordList.get(info.position);

        if (item.getItemId() == 1) { // Edit
            showEditDialog(selectedWord);
            return true;
        } else if (item.getItemId() == 2) { // Delete
            dbHelper.deleteWord(selectedWord.getId());
            updateList(etSearch.getText().toString());
            return true;
        }
        return super.onContextItemSelected(item);
    }

    private void showEditDialog(Word word) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle("Edit Word");
        View view = getLayoutInflater().inflate(R.layout.dialog_edit, null);
        EditText etWord = view.findViewById(R.id.etWord);
        EditText etDef = view.findViewById(R.id.etDefinition);
        etWord.setText(word.getWord());
        etDef.setText(word.getDefinition());
        builder.setView(view);
        builder.setPositiveButton("Save", (dialog, which) -> {
            word.setWord(etWord.getText().toString());
            word.setDefinition(etDef.getText().toString());
            dbHelper.updateWord(word);
            updateList(etSearch.getText().toString());
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }
}