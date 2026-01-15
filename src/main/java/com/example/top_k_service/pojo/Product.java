package com.example.top_k_service.pojo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Table
@Entity
@Getter
@Setter
public class Product {
    @Id
    private int id;
    private String name;
    private String category;
    private int viewCount;
    private int orderCount;
    private int score;
    private int version;
}
