package org.example;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class Translator {
    HashMap<String,String> dictionary = new HashMap<>();

    public Translator() { }

    public Translator(HashMap<String,String> dictionary) {
        this.dictionary = dictionary;
    }

    public HashMap<String,String> getDictionary() {
        return dictionary;
    }

    public void add(String key, String value) {
        dictionary.put(key.toLowerCase(), value.toLowerCase());
    }

    public boolean remove(String key) {
        boolean removed = dictionary.remove(key.toLowerCase()) != null;
        boolean removedByValue = dictionary.entrySet()
                .removeIf(entry -> entry.getValue().equalsIgnoreCase(key));

        return removed || removedByValue;
    }

    public String translate(String key) {
        return dictionary.getOrDefault(key.toLowerCase(), key);
    }

    public String translateSentence(String sentence) {
        List<String> sentenceList = List.of(sentence.split(" "));
        StringBuilder sentenceBuilder = new StringBuilder();
        for (String word : sentenceList) {
            String translatedWord = dictionary.getOrDefault(word.toLowerCase(), word);
            sentenceBuilder.append(translatedWord).append(" ");
        }
        return sentenceBuilder.toString().trim();
    }

    public static void workflow() {
        Scanner scanner = new Scanner(System.in);
        Translator translator = new Translator();

        while (true) {
            System.out.println("\nEnter what you want to do: ");
            System.out.println("[1] Add a translation");
            System.out.println("[2] Delete a translation");
            System.out.println("[3] Translate a word");
            System.out.println("[4] Translate a sentence");
            System.out.println("[5] Exit");
            System.out.print("Choice: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter word: ");
                    String addKey = scanner.nextLine();
                    System.out.print("Enter translation: ");
                    String addValue = scanner.nextLine();
                    translator.add(addKey, addValue);
                    System.out.println("Added!");
                    break;

                case "2":
                    System.out.print("Enter word to remove: ");
                    String removeWord = scanner.nextLine();
                    if (!translator.remove(removeWord)) {
                        System.out.println("Word not found");
                    } else {
                        System.out.println("Word removed successfully");
                    }
                    break;

                case "3":
                    System.out.print("Enter word to translate: ");
                    String word = scanner.nextLine();
                    System.out.println("Translation: " + translator.translate(word));
                    break;

                case "4":
                    System.out.print("Enter sentence: ");
                    String sentence = scanner.nextLine();
                    System.out.println("Translation: " + translator.translateSentence(sentence));
                    break;

                case "5":
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
