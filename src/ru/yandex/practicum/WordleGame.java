package ru.yandex.practicum;


import java.util.*;

public class WordleGame {

    private String answer;
    private int attempts;
    private WordleDictionary dictionary;
    private static final int MASK_LENGTH = 5;

    private final Set<String> wrongWords = new HashSet<>();

    public WordleGame(WordleDictionary dictionary, int attempts) {
        this.answer = dictionary.getRandomWord();
        this.attempts = attempts;
        this.dictionary = dictionary;
    }

    public String wordCheck(String word) {
        StringBuilder check = new StringBuilder();
        for (int i = 0; i < word.length(); i++) {
            char wordChar = word.charAt(i);
            char answerChar = answer.charAt(i);
            if (wordChar == answerChar) {
                check.append("+");
            } else if (answer.indexOf(wordChar) != -1) {
                check.append("^");
            } else {
                check.append("-");
            }
        }
        return check.toString();
    }

    public String getHint(String mask, List<String> userInputs) {
        if (mask.equals("-----")) {
            return dictionary.getRandomWord();
        }

        List<String> allAppropriateWords = new ArrayList<>();
        for (String word : dictionary.getWords()) {
            if (!userInputs.contains(word)) {
                allAppropriateWords.add(word);
            }
        }
        List<String> hintWords = new ArrayList<>();

        for (String word : allAppropriateWords) {
            if (!wrongWords.contains(word) && maskCheck(word, mask)) {
                hintWords.add(word);
            } else {
                wrongWords.add(word);
            }
        }
        if (hintWords.isEmpty()) {
            return "";
        } else {
            Random random = new Random();
            return hintWords.get(random.nextInt(hintWords.size()));
        }
    }

    public boolean maskCheck(String word, String mask) {
        for (int i = 0; i < MASK_LENGTH; i++) {
            char wordChar = word.charAt(i);
            char answerChar = answer.charAt(i);
            char maskChar = mask.charAt(i);

            switch (maskChar) {
                case '+':
                    if (wordChar != answerChar) {
                        return false;
                    }
                    break;
                case '^':
                    if (!answer.contains(wordChar + "")) {
                        return false;
                    }
                    break;
                case '-':
                    break;
                default:
                    return false;
            }
        }
        return true;
    }

    public void countAttempt() {
        attempts--;
    }

    public String getAnswer() {
        return answer;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

}
