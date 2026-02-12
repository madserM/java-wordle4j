package ru.yandex.practicum;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class WordleDictionary {
    private final Set<String> words;
    private static final String REGEX_MASK = "[а-яёА-ЯЁ]{5}";

    public WordleDictionary(Set<String> words) {
        this.words = words;
    }

    public String getRandomWord() {
        Random random = new Random();
        List<String> wordList = new ArrayList<>(words);
        return wordList.get(random.nextInt(wordList.size()));
    }

    public static String normalizeWord(String word) {
        if (word.isEmpty()) {
            return "";
        } else if (!word.matches(REGEX_MASK)) {
            return "не соответствует маске";
        } else {
            return word.trim().toLowerCase().replace('ё', 'е');
        }
    }

    public Set<String> getWords() {
        return words;
    }
}
