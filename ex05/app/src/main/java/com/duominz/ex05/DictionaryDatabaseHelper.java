package com.duominz.ex05;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DictionaryDatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "dictionary.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_WORDS = "words";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_WORD = "word";
    private static final String COLUMN_DEFINITION = "definition";
    private static final String COLUMN_IS_FAVORITE = "is_favorite";
    private static final String COLUMN_IS_HISTORY = "is_history";

    public DictionaryDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_WORDS + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_WORD + " TEXT, " +
                COLUMN_DEFINITION + " TEXT, " +
                COLUMN_IS_FAVORITE + " INTEGER DEFAULT 0, " +
                COLUMN_IS_HISTORY + " INTEGER DEFAULT 0)";
        db.execSQL(createTable);

        // Pre-fill some data
        insertInitialData(db);
    }

    private void insertInitialData(SQLiteDatabase db) {
        insertWord(db, "Apple", "Quả táo");
        insertWord(db, "Banana", "Quả chuối");
        insertWord(db, "Cat", "Con mèo");
    }

    private void insertWord(SQLiteDatabase db, String word, String def) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_WORD, word);
        values.put(COLUMN_DEFINITION, def);
        db.insert(TABLE_WORDS, null, values);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_WORDS);
        onCreate(db);
    }

    public long addWord(Word word) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_WORD, word.getWord());
        values.put(COLUMN_DEFINITION, word.getDefinition());
        return db.insert(TABLE_WORDS, null, values);
    }

    public void updateWord(Word word) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_WORD, word.getWord());
        values.put(COLUMN_DEFINITION, word.getDefinition());
        db.update(TABLE_WORDS, values, COLUMN_ID + " = ?", new String[]{String.valueOf(word.getId())});
    }

    public void deleteWord(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_WORDS, COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
    }

    public void setFavorite(int id, boolean isFavorite) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_IS_FAVORITE, isFavorite ? 1 : 0);
        db.update(TABLE_WORDS, values, COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
    }

    public void setHistory(int id, boolean isHistory) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_IS_HISTORY, isHistory ? 1 : 0);
        db.update(TABLE_WORDS, values, COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
    }

    public List<Word> searchWords(String query) {
        List<Word> words = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_WORDS, null, COLUMN_WORD + " LIKE ?", new String[]{query + "%"}, null, null, COLUMN_WORD + " ASC");
        if (cursor.moveToFirst()) {
            do {
                words.add(new Word(
                        cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_WORD)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DEFINITION)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_IS_FAVORITE)) == 1
                ));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return words;
    }

    public List<Word> getHistory() {
        return getWordsByColumn(COLUMN_IS_HISTORY);
    }

    public List<Word> getFavorites() {
        return getWordsByColumn(COLUMN_IS_FAVORITE);
    }

    private List<Word> getWordsByColumn(String columnName) {
        List<Word> words = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_WORDS, null, columnName + " = 1", null, null, null, null);
        if (cursor.moveToFirst()) {
            do {
                words.add(new Word(
                        cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_WORD)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DEFINITION)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_IS_FAVORITE)) == 1
                ));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return words;
    }
}