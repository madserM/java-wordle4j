package ru.yandex.practicum;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import exceptions.LogFileException;
import exceptions.WDLoaderException;

public class Wordle {
    private static final String DICTIONARY = "words_ru.txt";

    private static final String START_MASK = "-----";
    private static final String WINNING_MASK = "+++++";
    private static final String STOP_WORD = "выход";
    private static final int CLUES_COUNT = 5;
    private static final int ATTEMPTS_COUNT = 6;

    private final WordleDictionary wd;

    public Wordle() throws WDLoaderException {
        this.wd = WordleDictionaryLoader.loadFromFile(DICTIONARY);
    }


    public static void main(String[] args) {
        try (LogFile log = new LogFile()) {
            log.addRecord("Запуск программы");
            Wordle wordle = new Wordle();
            log.addRecord("Загрузка словаря");

            wordle.start(log);
        } catch (WDLoaderException | LogFileException e) {
            System.out.println(e.getMessage());
            System.exit(1);
        }
    }

    private void start(LogFile log) throws LogFileException {
        WordleGame game = new WordleGame(wd, ATTEMPTS_COUNT);

        log.addRecord("Начало игры");
        log.addRecord("Загадано слово: " + game.getAnswer());
        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++");
        System.out.println("Wordie - угадай слово из 5 русских букв");
        System.out.println("Количество попыток:" + ATTEMPTS_COUNT);
        System.out.println("Количество подсказок:" + CLUES_COUNT + "шт" + "Для подсказки просто нажмите Enter");
        System.out.println("Введите \"" + STOP_WORD + "\" для выхода из программы");
        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++");

        Scanner scanner = new Scanner(System.in);
        List<String> userWords = new ArrayList<>();
        String mask = START_MASK;
        int countUsedHint = 0;
        while (game.getAttempts() > 0) {
            System.out.print("Введите слово (осталось попыток - " + game.getAttempts() + "): ");
            String inputWord = WordleDictionary.normalizeWord(scanner.nextLine());
            log.addRecord("Введено слово: " + inputWord);
            if (inputWord.equals(STOP_WORD)) {
                log.addRecord("Принудительный выход из игры (введено СТОП слово)");
                System.out.println("Выход из игры");
                break;
            } else if (inputWord.isEmpty()) {
                if (countUsedHint < CLUES_COUNT) {
                    log.addRecord("Запрошена подсказка");
                    inputWord = game.getHint(mask, userWords);
                    if (inputWord.isEmpty()) {
                        log.addRecord("Слов для подсказки не найдено");
                        System.out.println("Слов для подсказки не найдено");
                    } else {
                        countUsedHint++;
                        log.addRecord(String.format("Подсказка (%d из %d): %s", countUsedHint, CLUES_COUNT, inputWord));
                        System.out.printf("Подсказка (%d из %d): %s\n", countUsedHint, CLUES_COUNT, inputWord);
                    }
                } else {
                    log.addRecord("Доступные подсказки закончились");
                    System.out.println("Доступные подсказки закончились");
                    continue;
                }

            } else if (!inputWord.matches("[а-яёА-ЯЁ]{5}")) {
                log.addRecord("Введенное слово не состоит из 5 букв кириллицы");
                System.out.println("Введенное слово не состоит из 5 букв кириллицы");
                continue;
            } else if (!wd.getWords().contains(inputWord)) {
                log.addRecord("Слово отсутствует в словаре");
                System.out.println("Слово отсутствует в словаре");
                continue;
            } else if (userWords.contains(inputWord)) {
                log.addRecord("Слово уже было введено");
                System.out.println("Слово уже было введено");
                continue;
            }

            userWords.add(inputWord);
            game.countAttempt();

            for (String userWord : userWords) {
                String tempMask = game.wordCheck(userWord);
                System.out.println(userWord + " [" + tempMask + "]");
            }
            mask = game.wordCheck(inputWord);
            log.addRecord("Совпадение: " + mask);

            if (mask.equals(WINNING_MASK)) {
                log.addRecord("Выйгрыш!");
                System.out.println("Выйгрыш!");
                return;
            }
        }
        if (game.getAttempts() == 0) {
            System.out.println("Пройгрыш. Правильное слово: " + game.getAnswer());
            log.addRecord("Пройгрыш. Правильное слово: " + game.getAnswer());
        }
    }

}