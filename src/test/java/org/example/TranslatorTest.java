package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

class TranslatorTest {
    private Translator translator;

    @BeforeEach
    void setUp() {
        translator = new Translator();
    }

    @Test
    @DisplayName("Конструктор без параметрів створює порожній словник")
    void testDefaultConstructor() {
        assertNotNull(translator.getDictionary());
        assertTrue(translator.getDictionary().isEmpty());
    }

    @Test
    @DisplayName("Конструктор з параметром ініціалізує словник")
    void testConstructorWithDictionary() {
        HashMap<String, String> dict = new HashMap<>();
        dict.put("hello", "привіт");
        dict.put("world", "світ");

        Translator translatorWithDict = new Translator(dict);

        assertEquals(2, translatorWithDict.getDictionary().size());
        assertEquals("привіт", translatorWithDict.translate("hello"));
    }

    @Test
    @DisplayName("Метод add додає переклад у словник")
    void testAdd() {
        translator.add("cat", "кіт");

        assertEquals("кіт", translator.translate("cat"));
        assertEquals(1, translator.getDictionary().size());
    }

    @Test
    @DisplayName("Метод add конвертує слова в нижній регістр")
    void testAddConvertsToLowerCase() {
        translator.add("DOG", "СОБАКА");

        assertEquals("собака", translator.translate("dog"));
        assertEquals("собака", translator.translate("DOG"));
    }

    @Test
    @DisplayName("Метод add перезаписує існуючий переклад")
    void testAddOverwritesExisting() {
        translator.add("car", "машина");
        translator.add("car", "автомобіль");

        assertEquals("автомобіль", translator.translate("car"));
        assertEquals(1, translator.getDictionary().size());
    }

    @Test
    @DisplayName("Метод remove видаляє переклад за ключем")
    void testRemoveByKey() {
        translator.add("book", "книга");

        assertTrue(translator.remove("book"));
        assertEquals("table", translator.translate("table"));
    }

    @Test
    @DisplayName("Метод remove видаляє переклад за значенням")
    void testRemoveByValue() {
        translator.add("apple", "яблуко");

        assertTrue(translator.remove("яблуко"));
        assertEquals("apple", translator.translate("apple"));
    }

    @Test
    @DisplayName("Метод remove ігнорує регістр")
    void testRemoveCaseInsensitive() {
        translator.add("house", "дім");

        assertTrue(translator.remove("HOUSE"));
    }

    @Test
    @DisplayName("Метод remove повертає false для неіснуючого слова")
    void testRemoveNonExistent() {
        assertFalse(translator.remove("nonexistent"));
    }

    @Test
    @DisplayName("Метод translate перекладає слово")
    void testTranslate() {
        translator.add("water", "вода");

        assertEquals("вода", translator.translate("water"));
    }

    @Test
    @DisplayName("Метод translate повертає оригінальне слово якщо переклад не знайдено")
    void testTranslateReturnsOriginalIfNotFound() {
        assertEquals("unknown", translator.translate("unknown"));
    }

    @Test
    @DisplayName("Метод translate не залежить від регістру")
    void testTranslateCaseInsensitive() {
        translator.add("sun", "сонце");

        assertEquals("сонце", translator.translate("SUN"));
        assertEquals("сонце", translator.translate("Sun"));
        assertEquals("сонце", translator.translate("sun"));
    }

    @Test
    @DisplayName("Метод translateSentence перекладає речення")
    void testTranslateSentence() {
        translator.add("hello", "привіт");
        translator.add("world", "світ");

        String result = translator.translateSentence("hello world");

        assertEquals("привіт світ", result);
    }

    @Test
    @DisplayName("Метод translateSentence перекладає частково")
    void testTranslateSentencePartial() {
        translator.add("i", "я");
        translator.add("love", "люблю");

        String result = translator.translateSentence("i love programming");

        assertEquals("я люблю programming", result);
    }

    @Test
    @DisplayName("Метод translateSentence працює з порожнім реченням")
    void testTranslateSentenceEmpty() {
        String result = translator.translateSentence("");

        assertEquals("", result);
    }

    @Test
    @DisplayName("Метод translateSentence працює з одним словом")
    void testTranslateSentenceSingleWord() {
        translator.add("cat", "кіт");

        String result = translator.translateSentence("cat");

        assertEquals("кіт", result);
    }

    @Test
    @DisplayName("Метод translateSentence зберігає порядок слів")
    void testTranslateSentencePreservesOrder() {
        translator.add("one", "один");
        translator.add("two", "два");
        translator.add("three", "три");

        String result = translator.translateSentence("one two three");

        assertEquals("один два три", result);
    }

    @Test
    @DisplayName("Метод getDictionary повертає словник")
    void testGetDictionary() {
        translator.add("red", "червоний");
        translator.add("blue", "синій");

        HashMap<String, String> dict = translator.getDictionary();

        assertNotNull(dict);
        assertEquals(2, dict.size());
        assertTrue(dict.containsKey("red"));
        assertTrue(dict.containsKey("blue"));
    }

}