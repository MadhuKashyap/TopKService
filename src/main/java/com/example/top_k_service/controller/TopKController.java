package com.example.top_k_service.controller;

import com.example.top_k_service.model.PopularityEvent;
import com.example.top_k_service.model.ProductData;
import com.example.top_k_service.service.ProductService;
import com.example.top_k_service.service.RedisService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
public class TopKController {
    private final ProductService productService;


    @RequestMapping("/top-k")
    public List<ProductData> fetchTopK(@RequestParam int k) {
        return productService.fetchTopK(k);
    }
    @RequestMapping(value = "/add-event", method = RequestMethod.POST)
    public ResponseEntity<String> addEvent(@RequestBody PopularityEvent event) {
        boolean flag = productService.addEvent(event);
        return flag == false ?ResponseEntity.badRequest().body("Failed") :
                ResponseEntity.ok("added event");
    }

}
