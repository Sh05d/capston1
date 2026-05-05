package org.example.capstone1.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.capstone1.ApiResponse.ApiResponse;
import org.example.capstone1.Model.Product;
import org.example.capstone1.Service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/get")
    public ResponseEntity<?> getProducts(){
        return ResponseEntity.status(200).body(productService.getProducts());
    }

    @PostMapping("/add")
    private ResponseEntity<?> addProduct(@RequestBody @Valid Product product, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        int result = productService.addProduct(product);
        if(result == 1){
            return ResponseEntity.status(400).body(new ApiResponse("Category ID not exist"));
        }else if(result == 2){
            return ResponseEntity.status(400).body(new ApiResponse("ID used already, try another one"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Product added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable String id,@RequestBody @Valid Product product, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        int result = productService.updateProduct(id,product);
        if(result == 1){
            return ResponseEntity.status(400).body(new ApiResponse("Category not exist"));
        }
        else if(result == 2){
            return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Product updated successfully"));

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable String id){
        if(productService.deleteProduct(id)){
            return ResponseEntity.status(200).body(new ApiResponse("Product deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
    }

    @GetMapping("/display-by-category/{categoryId}")
    public ResponseEntity<?> productsByCategory(@PathVariable String categoryId){
        ArrayList<Product> products = productService.productsByCategory(categoryId);
        if(products == null){
            return ResponseEntity.status(400).body(new ApiResponse("Category not found"));
        }
        if(products.isEmpty()){
            return ResponseEntity.status(200).body(new ApiResponse("There no product in this category"));
        }
        return ResponseEntity.status(200).body(products);
    }

    @GetMapping("/display-in-range/{minPrice}/{maxPrice}")
    public ResponseEntity<?> productsInPriceRange(@PathVariable double minPrice, @PathVariable double maxPrice){
        ArrayList<Product> products = productService.productsInPriceRange(minPrice,maxPrice);
        if(products == null){
            return ResponseEntity.status(400).body(new ApiResponse("Min and Max both should be positive and Min less than Max"));
        }
        if(products.isEmpty()){
            return ResponseEntity.status(200).body(new ApiResponse("There no product in this range"));
        }
        return ResponseEntity.status(200).body(products);
    }

    @GetMapping("/display-by-category-and-range/{categoryId}/{minPrice}/{maxPrice}")
    public ResponseEntity<?> productsByCategoryAndPriceRange(@PathVariable String categoryId, @PathVariable double minPrice, @PathVariable double maxPrice){
        ArrayList<Product> products = productService.productsByCategoryAndPriceRange(categoryId,minPrice,maxPrice);
        if(products == null){
            return ResponseEntity.status(400).body(new ApiResponse("Category not found or min/max values can't be negative"));
        }
        if(products.isEmpty()){
            return ResponseEntity.status(200).body(new ApiResponse("No products found in this category and price range"));
        }
        return ResponseEntity.status(200).body(products);
    }
}
