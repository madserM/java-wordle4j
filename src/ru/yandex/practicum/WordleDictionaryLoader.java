package ru.yandex.practicum;

import exceptions.WDLoaderException;

import java.util.List;
import java.util.ArrayList;
import java.nio.charset.StandardCharsets;
import java.io.IOException;
import java.io.FileReader;
import java.io.BufferedReader;


public class WordleDictionaryLoader {

    public static WordleDictionary loadFromFile(String fileName) throws WDLoaderException {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName, StandardCharsets.UTF_8))) {
            List<String> words = new ArrayList<>();
            while (br.ready()) {
                String word = WordleDictionary.normalizeWord(br.readLine());
                if (word.matches("[а-яёА-ЯЁ]{5}")) {
                    words.add(word);
                }
            }
            return new WordleDictionary(words);
        } catch (IOException e) {
            throw new WDLoaderException("Ошибка при чтении файла словаря: " + fileName);
        }
    }


}
