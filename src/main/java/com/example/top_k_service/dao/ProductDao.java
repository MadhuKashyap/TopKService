package com.example.top_k_service.dao;

import com.example.top_k_service.pojo.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface ProductDao extends JpaRepository<Product, Integer> {
    @Modifying
    @Query("""
            update product p set p.viewCount = p.viewCount + 1, p.score = p.score + 1, p.version = p.version + 1
            where p.id = :prodId and p.version = :version
            """)
    public int updateViewCount(int prodId, int version);

}
