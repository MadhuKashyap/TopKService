package com.example.top_k_service.pojo;

import com.example.top_k_service.enums.IdemStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Table
@Entity
@Getter
@Setter
public class Idempotency {
    @Id
    private int eventId;
    private IdemStatus status;
}

