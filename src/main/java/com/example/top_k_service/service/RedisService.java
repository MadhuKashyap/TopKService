package com.example.top_k_service.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@AllArgsConstructor
public class RedisService {
    private final Map<Integer, Set<Integer>> scoreToProdSetMap = new TreeMap<>(new Comparator<Integer>() {
        @Override
        public int compare(Integer o1, Integer o2) {
            return o2 - o1;
        }
    });
    private final HashMap<Integer, Integer> prodToScoreMap = new HashMap<>();

    public synchronized void incrementScore(int prodId, int delta) {

        int oldScore = prodToScoreMap.getOrDefault(prodId, 0);
        int newScore = oldScore + delta;

        // remove from old score bucket
        if (scoreToProdSetMap.containsKey(oldScore)) {
            scoreToProdSetMap.get(oldScore).remove(prodId);
            if (scoreToProdSetMap.get(oldScore).isEmpty()) {
                scoreToProdSetMap.remove(oldScore);
            }
        }

        // add to new score bucket
        scoreToProdSetMap
                .computeIfAbsent(newScore, k -> new HashSet<>())
                .add(prodId);

        prodToScoreMap.put(prodId, newScore);
    }

    // ZREVRANGE 0 k-1 equivalent
    public List<Integer> fetchTopK(int k) {
        List<Integer> result = new ArrayList<>();

        for (Map.Entry<Integer, Set<Integer>> entry : scoreToProdSetMap.entrySet()) {
            for (Integer prodId : entry.getValue()) {
                result.add(prodId);
                if (result.size() == k) {
                    return result;
                }
            }
        }
        return result;
    }
}
