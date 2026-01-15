package com.example.top_k_service.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PopularityEvent {
    private int eventId;
    private int productId;
    private EventType type;

    public enum EventType {
        VIEW, ORDER
    }
}