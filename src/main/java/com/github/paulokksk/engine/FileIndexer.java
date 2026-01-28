package com.github.paulokksk.engine;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class FileIndexer {

    public void indexFiles(File folder, InvertedIndex index) {
        if (!folder.isDirectory()) {
            System.out.println("Erro: O caminho não é uma pasta válida.");
            return;
        }

        File[] files = folder.listFiles();
        if (files == null) return;

        long startTime = System.currentTimeMillis();
        int fileCount = 0;

        for (File file : files) {
            if (file.isFile() && file.getName().endsWith(".txt")) {
                parseFile(file, index);
                fileCount++;
            }
        }

        long endTime = System.currentTimeMillis();
        System.out.println("Indexação concluída! " + fileCount + " arquivos processados em " + (endTime - startTime) + "ms.");
    }

    private void parseFile(File file, InvertedIndex index) {
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Regex simples: Divide por qualquer coisa que NÃO seja letra ou número
                // Isso remove vírgulas, pontos, espaços, etc.
                String[] words = line.split("\\W+");

                for (String word : words) {
                    if (!word.isBlank()) {
                        index.addTerm(word, file.getName());
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler arquivo: " + file.getName());
        }
    }
}