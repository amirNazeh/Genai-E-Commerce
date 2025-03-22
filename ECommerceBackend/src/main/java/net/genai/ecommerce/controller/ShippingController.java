package net.genai.ecommerce.controller;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.genai.ecommerce.model.Shipping;
import net.genai.ecommerce.response.ErrorResponse;
import net.genai.ecommerce.response.OkResponse;
import net.genai.ecommerce.service.ShippingService;

@RestController
@RequestMapping("/ecommerce")
@CrossOrigin(origins = { "http://localhost:4200/", "http://localhost:4300/", "http://dashboard.genai-test.site" ,
"http://genai-test.site"})
public class ShippingController {
    @Autowired
    public ShippingService shippingService;

    @PostMapping("/addshipping")
    public ResponseEntity<?> addShipping(@RequestBody Shipping shipping) {
        Shipping newShipping = shippingService.saveShipping(shipping);
        return ResponseEntity.ok(newShipping);
    }

    @GetMapping("/getshipping")
    public ResponseEntity<?> getShippings() {
        List<Shipping> shippings = shippingService.getShippings();
        return ResponseEntity.ok(shippings);
    }

    @GetMapping("/getshipping/{shippingId}")
    public ResponseEntity<?> getOneShipping(@PathVariable UUID shippingId) {
        Optional<Shipping> shipping = shippingService.getOneShipping(shippingId);
        if (shipping.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("Shipping with ID " + shippingId + " not found."));
        }
        return ResponseEntity.ok(shipping.get());
    }

    @PostMapping("/deleteshipping")
    public ResponseEntity<?> deleteShipping(@RequestBody Shipping shipping) {
        Optional<Shipping> deleteShipping = shippingService.deleteShipping(shipping.getShippingId());
        if (deleteShipping.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("Shipping with ID " + shipping.getShippingId() + " not found."));
        }
        return ResponseEntity.ok(new OkResponse("the Shipping is deleted"));

    }

    @PostMapping("/updateshipping")
    public ResponseEntity<?> updateShipping(@RequestBody Shipping shipping) {
        if (shipping.getShippingId() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponse("Shipping ID not exist"));
        }
        Optional<Shipping> updatedShipping = shippingService.updateShipping(shipping);
        if (updatedShipping.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("Shipping with ID " + shipping.getShippingId() + " not found."));
        }
        return ResponseEntity.ok(updatedShipping.get());

    }
}
