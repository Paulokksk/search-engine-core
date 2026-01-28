package com.github.paulokksk.engine;

import java.util.*;

public class InvertedIndex {

    // Mudança: Agora mapeamos Termo -> {Arquivo -> Quantidade}
    private final Map<String, Map<String, Integer>> index;

    public InvertedIndex() {
        this.index = new HashMap<>();
    }

    public void addTerm(String word, String fileName) {
        String term = word.toLowerCase();

        // Cria o mapa do termo se não existir
        index.putIfAbsent(term, new HashMap<>());

        // Pega o mapa de arquivos desse termo
        Map<String, Integer> fileCounts = index.get(term);

        // Incrementa a contagem para esse arquivo
        fileCounts.put(fileName, fileCounts.getOrDefault(fileName, 0) + 1);
    }

    // Agora retornamos o mapa com as contagens, não apenas os nomes
    public Map<String, Integer> search(String query) {
        return index.getOrDefault(query.toLowerCase(), Collections.emptyMap());
    }
}