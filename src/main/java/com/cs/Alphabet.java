package com.cs;

public class Alphabet {
    private final String letters = "AĂÂBCDEFGHIÎJKLMNOPQRSȘTȚUVWXYZ";
    private final String lettersByFrequency = "EIARTNULCOSDPMĂVÎȚȘGZBFÂHKJXYWQ";

    public String getLetters() {
        return letters;
    }

    public int size() {
        return letters.length();
    }

    public boolean isValidChar(char c) {
        if (c == ' ') return true;
        return letters.indexOf(Character.toUpperCase(c)) != -1;
    }

    public String normalize(String text) {
        text = text.replace('Î', 'I');
        StringBuilder sb = new StringBuilder();
        for (char c : text.toUpperCase().toCharArray()) {
            if (letters.indexOf(c) != -1) sb.append(c);
        }
        return sb.toString();
    }

    public void validate(String text, String name) {
        for (char c : text.toCharArray()) {
            if (!isValidChar(c)) {
                throw new IllegalArgumentException(
                        "Invalid character '" + c + "' in " + name +
                                ". Only Romanian letters [A–Z, Ă, Â, Î, Ș, Ț] and spaces are allowed."
                );
            }
        }
    }

    public char[] getLeastFrequent(int n) {
        if (n <= 0 || n > lettersByFrequency.length()) {
            throw new IllegalArgumentException("Invalid number of letters requested");
        }
        return lettersByFrequency.substring(lettersByFrequency.length() - n).toCharArray();
    }
}
