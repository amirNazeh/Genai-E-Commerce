package net.genai.ecommerce.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import net.genai.ecommerce.service.MarketingIdService;

@RestController
@RequestMapping("/api/marketingIds")
public class MarketingIdsController {

    @Autowired
    private MarketingIdService service;


    @GetMapping("/getIds")
    public ResponseEntity<Map<String, String>> getMarketingIds() {
        return ResponseEntity.ok(service.getTable().getData());
    }

    @PatchMapping("/updateIds")
    public ResponseEntity<Map<String, String>> updateMarketingIds(@RequestBody Map<String, String> updates) {
        return ResponseEntity.ok(service.patch(updates).getData());
    }
}
