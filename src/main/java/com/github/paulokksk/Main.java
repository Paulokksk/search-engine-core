package com.github.paulokksk;

import com.github.paulokksk.engine.FileIndexer;
import com.github.paulokksk.engine.InvertedIndex;

import java.io.File;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        InvertedIndex index = new InvertedIndex();
        FileIndexer indexer = new FileIndexer();
        File dataFolder = new File("dados");

        if (!dataFolder.exists()) {
            System.out.println("Crie a pasta 'dados' na raiz!");
            return;
        }

        System.out.println("🚀 Indexando arquivos...");
        indexer.indexFiles(dataFolder, index);

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("\n🔍 Buscar termo (ou 'sair'): ");
            String query = scanner.nextLine();

            if (query.equalsIgnoreCase("sair")) break;

            long start = System.nanoTime();
            Map<String, Integer> results = index.search(query);
            long end = System.nanoTime();

            if (results.isEmpty()) {
                System.out.println("❌ Não encontrado.");
            } else {
                System.out.println("✅ Encontrado em " + results.size() + " arquivos.");

                // ALGORITMO DE ORDENAÇÃO (Ranking)
                results.entrySet().stream()
                        .sorted((a, b) -> b.getValue().compareTo(a.getValue())) // Ordena do maior valor para o menor
                        .forEach(entry -> {
                            System.out.printf("   📄 %-15s (Relevância: %d ocorrências)%n", entry.getKey(), entry.getValue());
                        });

                System.out.println("⏱ Tempo: " + (end - start) + " ns");
            }
        }
    }
}