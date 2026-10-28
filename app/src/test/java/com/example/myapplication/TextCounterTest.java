package com.example.myapplication;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

/**
 * Unit tests for the {@link TextCounter} class.
 * Ensures 100% code coverage across all classes, functions, and branches.
 */
public class TextCounterTest {

    // =========================================================================
    // Constructor & Null/Empty Handling Tests
    // =========================================================================

    @Test
    public void testConstructor_withNormalText() {
        TextCounter counter = new TextCounter("Hello World");
        assertEquals(2, counter.getWordCount());
        assertEquals(10, counter.getLetterCount());
        assertEquals(0, counter.getNumberCount());
        assertEquals(0, counter.getSymbolCount());
        assertEquals(11, counter.getTotalCharacterCount());
    }

    @Test
    public void testConstructor_withNull_fallsBackToEmptyString() {
        TextCounter counter = new TextCounter(null);
        assertEquals(0, counter.getWordCount());
        assertEquals(0, counter.getLetterCount());
        assertEquals(0, counter.getNumberCount());
        assertEquals(0, counter.getSymbolCount());
        assertEquals(0, counter.getTotalCharacterCount());
    }

    @Test
    public void testConstructor_withEmptyString() {
        TextCounter counter = new TextCounter("");
        assertEquals(0, counter.getWordCount());
        assertEquals(0, counter.getLetterCount());
        assertEquals(0, counter.getNumberCount());
        assertEquals(0, counter.getSymbolCount());
        assertEquals(0, counter.getTotalCharacterCount());
    }

    // =========================================================================
    // Total Character Count Tests
    // =========================================================================

    @Test
    public void testGetTotalCharacterCount_variousLengths() {
        assertEquals(5, new TextCounter("12345").getTotalCharacterCount());
        assertEquals(1, new TextCounter(" ").getTotalCharacterCount());
        assertEquals(6, new TextCounter("a b c ").getTotalCharacterCount());
    }

    // =========================================================================
    // Word Counting Tests (countWords)
    // =========================================================================

    @Test
    public void testCountWords_nullInput_returnsZero() {
        assertEquals(0, TextCounter.countWords(null));
    }

    @Test
    public void testCountWords_emptyString_returnsZero() {
        assertEquals(0, TextCounter.countWords(""));
    }

    @Test
    public void testCountWords_whitespaceOnly_returnsZero() {
        assertEquals(0, TextCounter.countWords("   "));
        assertEquals(0, TextCounter.countWords("\t\n\r   \n"));
    }

    @Test
    public void testCountWords_singleWord() {
        assertEquals(1, TextCounter.countWords("Hello"));
        assertEquals(1, TextCounter.countWords("   Word   "));
    }

    @Test
    public void testCountWords_multipleWordsAndIrregularSpacing() {
        String text = "   Programų   sistemų   inžinerija \t testavimas \n laboratorinis   ";
        assertEquals(5, TextCounter.countWords(text));
    }

    // =========================================================================
    // Letter Counting Tests (countLetters)
    // =========================================================================

    @Test
    public void testCountLetters_nullInput_returnsZero() {
        assertEquals(0, TextCounter.countLetters(null));
    }

    @Test
    public void testCountLetters_emptyString_returnsZero() {
        assertEquals(0, TextCounter.countLetters(""));
    }

    @Test
    public void testCountLetters_onlyLetters_asciiAndLithuanian() {
        assertEquals(5, TextCounter.countLetters("Hello"));
        // Lithuanian characters: Ą, č, ę, ė, į, š, ų, ū, ž (9 letters)
        assertEquals(9, TextCounter.countLetters("Ąčęėįšųūž"));
    }

    @Test
    public void testCountLetters_mixedWithNonLetters() {
        assertEquals(5, TextCounter.countLetters("Labas 123 !@#"));
    }

    @Test
    public void testCountLetters_noLettersPresent() {
        assertEquals(0, TextCounter.countLetters("1234567890 !@#$%^&*()"));
    }

    // =========================================================================
    // Number/Digit Counting Tests (countNumbers)
    // =========================================================================

    @Test
    public void testCountNumbers_nullInput_returnsZero() {
        assertEquals(0, TextCounter.countNumbers(null));
    }

    @Test
    public void testCountNumbers_emptyString_returnsZero() {
        assertEquals(0, TextCounter.countNumbers(""));
    }

    @Test
    public void testCountNumbers_onlyDigits() {
        assertEquals(10, TextCounter.countNumbers("0123456789"));
    }

    @Test
    public void testCountNumbers_mixedWithLettersAndSymbols() {
        assertEquals(4, TextCounter.countNumbers("Versija 2.0.1 beta 9"));
    }

    @Test
    public void testCountNumbers_noDigitsPresent() {
        assertEquals(0, TextCounter.countNumbers("Tik tekstas be skaičių!"));
    }

    // =========================================================================
    // Symbol Counting Tests (countSymbols)
    // =========================================================================

    @Test
    public void testCountSymbols_nullInput_returnsZero() {
        assertEquals(0, TextCounter.countSymbols(null));
    }

    @Test
    public void testCountSymbols_emptyString_returnsZero() {
        assertEquals(0, TextCounter.countSymbols(""));
    }

    @Test
    public void testCountSymbols_excludesWhitespace() {
        // Spaces, tabs, and newlines must NOT be counted as symbols
        assertEquals(0, TextCounter.countSymbols("   \t  \n  \r  "));
    }

    @Test
    public void testCountSymbols_variousSpecialCharacters() {
        // Punctuation and special characters: !, @, #, $, %, ^, &, *, (, ) -> 10 symbols
        assertEquals(10, TextCounter.countSymbols("!@#$%^&*()"));
        // Punctuation within sentence: , ! ? : ; - . -> 7 symbols
        assertEquals(7, TextCounter.countSymbols("Labas, pasauli! Kaip sekasi? Štai: vienas; du - trys."));
    }

    @Test
    public void testCountSymbols_mixedInput() {
        assertEquals(2, TextCounter.countSymbols("Kaina: 100€")); // ':' and '€'
    }

    @Test
    public void testCountSymbols_noSymbolsPresent() {
        assertEquals(0, TextCounter.countSymbols("Tikra raide 123 ir tarpai"));
    }

    // =========================================================================
    // Comprehensive Integrated Case
    // =========================================================================

    @Test
    public void testComprehensiveInput() {
        String input = "Labas 2026 metais! Ar veikia testai? #123";
        TextCounter counter = new TextCounter(input);

        // Words: "Labas", "2026", "metais!", "Ar", "veikia", "testai?", "#123" -> 7
        assertEquals(7, counter.getWordCount());
        // Letters: L, a, b, a, s, m, e, t, a, i, s, A, r, v, e, i, k, i, a, t, e, s, t, a, i -> 25
        assertEquals(25, counter.getLetterCount());
        // Digits: 2, 0, 2, 6, 1, 2, 3 -> 7
        assertEquals(7, counter.getNumberCount());
        // Symbols: !, ?, # -> 3
        assertEquals(3, counter.getSymbolCount());
        // Total chars: 41
        assertEquals(41, counter.getTotalCharacterCount());
    }
}
