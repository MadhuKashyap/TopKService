package com.example.top_k_service.pojo;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Table(name = "zset")
@Entity
@Getter
@Setter
@AllArgsConstructor
public class Zset {
    private int productId;
    private int score;
}
