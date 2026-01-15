package com.example.top_k_service.service;

import com.example.top_k_service.dao.IdempotencyDao;
import com.example.top_k_service.dao.ProductDao;
import com.example.top_k_service.enums.IdemStatus;
import com.example.top_k_service.model.PopularityEvent;
import com.example.top_k_service.model.ProductData;
import com.example.top_k_service.pojo.Idempotency;
import com.example.top_k_service.pojo.Product;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@AllArgsConstructor
public class ProductService {
    private final Helper helper;
    private final ProductDao productDao;
    private final RedisService redisService;
    private final IdempotencyDao idempotencyDao;

    public List<ProductData> fetchTopK(int k) {
        List<Integer> topProdIds = redisService.fetchTopK(k);
        return topProdIds.stream().map(x->
                helper.convertToProductData(productDao.findById(x).get())).toList();
    }

    public boolean addEvent(PopularityEvent event) {
        Optional<Idempotency> i = idempotencyDao.findById(event.getEventId());
        if(i.isPresent()) {
            if(i.get().getStatus().equals(IdemStatus.SUCCESS))
                return true;
            else if(i.get().getStatus().equals(IdemStatus.IN_PROGRESS))
                throw new RuntimeException("Retry in progress");
        }
        else
            idempotencyDao.save(helper.createIdemObject(event.getEventId(), IdemStatus.IN_PROGRESS));
        try {
            int delta = event.getType() == PopularityEvent.EventType.VIEW ? 1 : 5;

            // HOT PATH: Redis only
            redisService.incrementScore(event.getProductId(), delta);
            productDao.save(helper.createProduct(event));

            idempotencyDao.updateStatus(event.getEventId(), IdemStatus.SUCCESS);
            return true;

        } catch (Exception e) {
            idempotencyDao.updateStatus(event.getEventId(), IdemStatus.FAILURE);
            throw e;
        }
    }
}
