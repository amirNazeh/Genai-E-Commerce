package net.genai.ecommerce.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.genai.ecommerce.model.MarketingIds;
import net.genai.ecommerce.request.MarketingIdRequest;
import net.genai.ecommerce.service.MarketingIdService;
@RestController
@RequestMapping("/api/marketingIds")
public class MarketingIdsController {

    @Autowired
    private MarketingIdService marketingIdService;

    @GetMapping
    public ResponseEntity<List<MarketingIds>> getAllIds() {
        return ResponseEntity.ok(marketingIdService.getIds());
    }

    @GetMapping("/{type}")
    public ResponseEntity<MarketingIds> getIdByType(@PathVariable String type) {
        return ResponseEntity.ok(marketingIdService.getMarketingIdByType(type));
    }

    @PostMapping
    public ResponseEntity<MarketingIds> createId(@RequestBody MarketingIdRequest request) {
        return ResponseEntity.ok(marketingIdService.createId(request));
    }

    @PutMapping("/{type}")
    public ResponseEntity<MarketingIds> updateId(@PathVariable String type, @RequestBody MarketingIds updatedId) {
        return ResponseEntity.ok(marketingIdService.editId(type, updatedId));
    }

    @DeleteMapping("/{type}")
    public ResponseEntity<String> deleteId(@PathVariable String type) {
        return ResponseEntity.ok(marketingIdService.deleteId(type));
    }
}
