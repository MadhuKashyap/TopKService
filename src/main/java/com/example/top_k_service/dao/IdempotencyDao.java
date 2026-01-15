package com.example.top_k_service.dao;

import com.example.top_k_service.enums.IdemStatus;
import com.example.top_k_service.pojo.Idempotency;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IdempotencyDao extends JpaRepository<Idempotency, Integer> {

    void updateStatus(int eventId, IdemStatus idemStatus);
}
