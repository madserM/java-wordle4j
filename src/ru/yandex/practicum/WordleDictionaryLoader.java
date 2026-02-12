package ru.yandex.practicum;

import exceptions.WDLoaderException;

import java.util.LinkedHashSet;
import java.nio.charset.StandardCharsets;
import java.io.IOException;
import java.io.FileReader;
import java.io.BufferedReader;
import java.util.Set;


public class WordleDictionaryLoader {

    public static WordleDictionary loadFromFile(String fileName) throws WDLoaderException {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName, StandardCharsets.UTF_8))) {
            Set<String> words = new LinkedHashSet<>();
            while (br.ready()) {
                String word = WordleDictionary.normalizeWord(br.readLine());
                if (!word.isEmpty() && !word.equals("не соответствует маске")) {
                    words.add(word);
                }
            }
            return new WordleDictionary(words);
        } catch (IOException e) {
            throw new WDLoaderException("Ошибка при чтении файла словаря: " + fileName);
        }
    }


}
