package com.example.myapplication;

/**
 * Helper class to analyze text and count words, letters, digits (numbers), and symbols.
 */
public class TextCounter {

    private final String text;

    public TextCounter(String text) {
        this.text = text != null ? text : "";
    }

    /**
     * Counts the number of words in the text.
     */
    public int getWordCount() {
        return countWords(this.text);
    }

    /**
     * Counts the number of letters in the text.
     */
    public int getLetterCount() {
        return countLetters(this.text);
    }

    /**
     * Counts the number of digits/numbers in the text.
     */
    public int getNumberCount() {
        return countNumbers(this.text);
    }

    /**
     * Counts the number of symbols/special characters (excluding letters, digits, and whitespace).
     */
    public int getSymbolCount() {
        return countSymbols(this.text);
    }

    /**
     * Counts total characters in the text.
     */
    public int getTotalCharacterCount() {
        return this.text.length();
    }

    // --- Static Utility Methods ---

    /**
     * Counts words separated by whitespace.
     */
    public static int countWords(String input) {
        if (input == null || input.trim().isEmpty()) {
            return 0;
        }
        return input.trim().split("\\s+").length;
    }

    /**
     * Counts letter characters.
     */
    public static int countLetters(String input) {
        if (input == null) return 0;
        int count = 0;
        for (char ch : input.toCharArray()) {
            if (Character.isLetter(ch)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts digit characters ('0'-'9').
     */
    public static int countNumbers(String input) {
        if (input == null) return 0;
        int count = 0;
        for (char ch : input.toCharArray()) {
            if (Character.isDigit(ch)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts symbol/special characters (not letter, digit, or whitespace).
     */
    public static int countSymbols(String input) {
        if (input == null) return 0;
        int count = 0;
        for (char ch : input.toCharArray()) {
            if (!Character.isLetterOrDigit(ch) && !Character.isWhitespace(ch)) {
                count++;
            }
        }
        return count;
    }
}
