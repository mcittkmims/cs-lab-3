package com.cs;

import java.util.*;

public class PlayfairCipher {
    private final Alphabet alphabet = new Alphabet();
    private final char[][] matrix;
    private final int rows = 5;
    private final int cols = 6;

    public PlayfairCipher(String key) {
        validateKey(key);
        key = validateKey(key);
        this.matrix = buildMatrix(key);
    }

    private String validateKey(String key) {
        alphabet.validate(key, "key");
        key = alphabet.normalize(key);
        if (key.length() < 7)
            throw new IllegalArgumentException("Playfair key must be at least 7 letters long after removing spaces.");
        return key;
    }

    private void validateText(String text, String name) {
        alphabet.validate(text, name);
    }

    private char[][] buildMatrix(String key) {
        String letters = alphabet.getLetters().replace("Î", "I");
        LinkedHashSet<Character> used = new LinkedHashSet<>();

        for (char c : key.toCharArray()) used.add(c);

        for (char c : letters.toCharArray()) used.add(c);

        char[][] m = new char[rows][cols];
        Iterator<Character> it = used.iterator();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (it.hasNext()) {
                    m[i][j] = it.next();
                }
            }
        }
        return m;
    }

    private int[] findPosition(char c) {
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                if (matrix[i][j] == c) return new int[]{i, j};
        throw new IllegalArgumentException("Character not found in matrix: " + c);
    }

    private String prepare(String text) {
        text = alphabet.normalize(text);
        List<String> pairs = new ArrayList<>();
        char[] leastFrequent = alphabet.getLeastFrequent(3);
        int repIndex = 0;

        int i = 0;
        String lastDup = "";

        while (i < text.length()) {
            char first = text.charAt(i);
            char second;

            if (i + 1 < text.length()) {
                second = text.charAt(i + 1);

                if (first == second) {
                    String currentDup = "" + first + second;
                    if (!currentDup.equals(lastDup)) {
                        repIndex = 0;
                        lastDup = currentDup;
                    }

                    second = leastFrequent[repIndex % leastFrequent.length];
                    repIndex++;

                    pairs.add("" + first + second);
                    i++;
                } else {
                    pairs.add("" + first + second);
                    repIndex = 0;
                    lastDup = "";
                    i += 2;
                }
            } else {
                second = leastFrequent[0];
                pairs.add("" + first + second);
                repIndex = 0;
                lastDup = "";
                i++;
            }
        }

        return String.join("", pairs);
    }

    public String encrypt(String text) {
        validateText(text, "text");
        return process(prepare(alphabet.normalize(text)), true);
    }

    public String decrypt(String text) {
        validateText(text, "cipher text");
        return process(alphabet.normalize(text), false);
    }

    private String process(String text, boolean encrypt) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < text.length(); i += 2) {
            char a = text.charAt(i);
            char b = text.charAt(i + 1);
            int[] p1 = findPosition(a);
            int[] p2 = findPosition(b);

            if (p1[0] == p2[0]) {
                out.append(matrix[p1[0]][(p1[1] + (encrypt ? 1 : cols - 1)) % cols]);
                out.append(matrix[p2[0]][(p2[1] + (encrypt ? 1 : cols - 1)) % cols]);
            } else if (p1[1] == p2[1]) {
                out.append(matrix[(p1[0] + (encrypt ? 1 : rows - 1)) % rows][p1[1]]);
                out.append(matrix[(p2[0] + (encrypt ? 1 : rows - 1)) % rows][p2[1]]);
            } else {
                out.append(matrix[p1[0]][p2[1]]);
                out.append(matrix[p2[0]][p1[1]]);
            }
        }
        return out.toString();
    }
}
