package ru.yandex.practicum;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;


class WordleTest {
    private WordleGame wg;
    private WordleDictionary wd;
    List<String> dictionaryList = List.of("абхаз", "абшид", "аваль", "аванс", "авеню");

    @BeforeEach
    public void init() {

        wd = new WordleDictionary(dictionaryList);
        wg = new WordleGame(wd, 6);
    }

    @Test
    public void shouldReturnTrueWhenWordCorrect() {
        wg.setAnswer("абхаз");
        Assertions.assertNotEquals("+++++", wg.wordCheck("авеню"));
        Assertions.assertEquals("+++++", wg.wordCheck("абхаз"));
    }

    @Test
    public void shouldReturnCorrectHintWord() {
        wg.setAnswer("абхаз");
        Assertions.assertEquals("абхаз", wg.getHint("++++-", List.of("абхас")));
    }

    @Test
    public void shouldGetDictionary() {
        Assertions.assertEquals(dictionaryList, wd.getWords());
    }





}
