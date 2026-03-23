package com.duominz.ex05;

import java.io.Serializable;

public class Word implements Serializable {
    private int id;
    private String word;
    private String definition;
    private boolean isFavorite;

    public Word(int id, String word, String definition, boolean isFavorite) {
        this.id = id;
        this.word = word;
        this.definition = definition;
        this.isFavorite = isFavorite;
    }

    public Word(String word, String definition) {
        this.word = word;
        this.definition = definition;
        this.isFavorite = false;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getWord() { return word; }
    public void setWord(String word) { this.word = word; }
    public String getDefinition() { return definition; }
    public void setDefinition(String definition) { this.definition = definition; }
    public boolean isFavorite() { return isFavorite; }
    public void setFavorite(boolean favorite) { isFavorite = favorite; }

    @Override
    public String toString() {
        return word;
    }
}