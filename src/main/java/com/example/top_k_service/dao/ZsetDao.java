package com.example.top_k_service.dao;

import com.example.top_k_service.pojo.Zset;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ZsetDao extends JpaRepository<Zset, Integer> {
}
