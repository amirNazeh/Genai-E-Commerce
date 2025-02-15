package net.genai.ecommerce.controller;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import net.genai.ecommerce.model.Product;
import net.genai.ecommerce.response.ErrorResponse;
import net.genai.ecommerce.response.OkResponse;
import net.genai.ecommerce.service.ProductService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
@RequestMapping("/ecommerce")
@CrossOrigin(origins = { "http://localhost:4200/", "http://localhost:4300/" })
public class ProductController {
    @Autowired
    private ProductService productService;
    @Autowired
    private ObjectMapper objectMapper;

    @PostMapping("/addproduct2")
    public ResponseEntity<?> addProduct(@RequestParam("product") String productJson,
            @RequestParam("images") MultipartFile[] images) {
        for (int i = 0; i < images.length; i++) {

            System.out.println(images[i].getOriginalFilename());
        }
        Product product;
        try {
            product = objectMapper.readValue(productJson, Product.class);
            Product savedProduct = productService.saveProduct(product);
            System.out.println(savedProduct);
            productService.storeImages(savedProduct, images);

            return ResponseEntity.ok(product);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
            return ResponseEntity.status(400).body(new OkResponse("error"));
        }

    }

    @GetMapping("/getallproducts")
    public ResponseEntity<?> getProducts() {
        List<Product> products = productService.getProducts();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/getproduct/{productId}")
    public ResponseEntity<?> getOneProduct(@PathVariable UUID productId) {
        Optional<Product> product = productService.getOneProduct(productId);
        if (product.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("Product with ID " + productId + " not found."));
        }
        return ResponseEntity.ok(product.get());
    }

    @PostMapping("/updateproduct")
    public ResponseEntity<?> updateProduct(@RequestBody Product product) {
        if (product.getProductId() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponse("Product_Id  not exist"));
        }
        Optional<Product> updateProduct = productService.updateProduct(product);
        if (updateProduct.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("Product with ID " + product.getProductId() + " not found."));
        }
        return ResponseEntity.ok(updateProduct);
    }

    @PostMapping("/delete/product")
    public ResponseEntity<?> deleteProduct(@RequestBody Product product) {
    	//Delete the folder which have the product ID
        Optional<Product> deleteProduct = productService.deleteProduct(product.getProductId());
        if (deleteProduct.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("Product with ID " + product.getProductId() + " not found."));
        }
        return ResponseEntity.ok(new OkResponse("the product is deleted"));
    }

    @GetMapping("/category/{categoryId}")
    public List<Product> getProductsByCategory(@PathVariable UUID categoryId) {
        return productService.getProductsByCategory(categoryId);
    }

}
