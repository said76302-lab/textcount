package com.example.myapplication;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class TextCounterTest {

    @Test
    public void testTextCounter() {
        String input = "Hello 123 World! #2024";
        TextCounter counter = new TextCounter(input);

        // "Hello", "123", "World!", "#2024" -> 4 words
        assertEquals(4, counter.getWordCount());

        // H, e, l, l, o, W, o, r, l, d -> 10 letters
        assertEquals(10, counter.getLetterCount());

        // 1, 2, 3, 2, 0, 2, 4 -> 7 numbers/digits
        assertEquals(7, counter.getNumberCount());

        // !, # -> 2 symbols
        assertEquals(2, counter.getSymbolCount());
    }
}
