package com.example.top_k_service.service;

import com.example.top_k_service.dao.ZsetDao;
import com.example.top_k_service.pojo.Zset;
import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

@Service
@AllArgsConstructor
@Getter
@Setter
public class Priority {
    public final ZsetDao zsetDao;

    //TODO Why cant we make this static
    private final PriorityQueue<Zset> pq = new PriorityQueue<>(new Comparator<Zset>() {
        @Override
        public int compare(Zset o1, Zset o2) {
            return o2.getScore() - o1.getScore();
        }
    });

    @PostConstruct
    public void createPQ() {
        List<Zset> zsetList = zsetDao.findAll();
        for(Zset zset : zsetList) {
            pq.add(new Zset(zset.getProductId(), zset.getScore()));
        }
    }
}
