package org.example.capstone1.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.capstone1.ApiResponse.ApiResponse;
import org.example.capstone1.Model.MerchantStock;
import org.example.capstone1.Service.MerchantStockService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/merchant-stock")
@RequiredArgsConstructor
public class MerchantStockController {

    private final MerchantStockService merchantStockService;

    @GetMapping("/get")
    public ResponseEntity<?> getMerchantStocks(){
        return ResponseEntity.status(200).body(merchantStockService.getMerchantStocks());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchantStock(@RequestBody @Valid MerchantStock merchantStock, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        int result = merchantStockService.addMerchantStock(merchantStock);
        switch(result){
            case 1:
                return ResponseEntity.status(400).body(new ApiResponse("Product not exist"));
            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("Merchant not exist"));
            case 3:
                return ResponseEntity.status(400).body(new ApiResponse("Stock should be more than 10 at start"));
            case 4:
                return ResponseEntity.status(400).body(new ApiResponse("ID already used"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Merchant stock added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchantStock(@PathVariable String id, @RequestBody @Valid MerchantStock merchantStock, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        int result = merchantStockService.updateMerchantStock(id,merchantStock);
        switch(result) {
            case 1:
                return ResponseEntity.status(400).body(new ApiResponse("Product not exist"));
            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("Merchant not exist"));
            case 3:
                return ResponseEntity.status(400).body(new ApiResponse("Merchant stock not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Merchant stock updated successfully"));

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchantStock(@PathVariable String id){
        if(merchantStockService.deleteMerchantStock(id)){
            return ResponseEntity.status(200).body(new ApiResponse("Merchant stock deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Merchant stock not found"));
    }

    @PutMapping("/add-stock/{productId}/{merchantId}/{amount}")
    public ResponseEntity<?> addStock(@PathVariable String productId, @PathVariable String merchantId, @PathVariable int amount){
        int result = merchantStockService.addStock(productId,merchantId,amount);
        switch(result){
            case 1:
                return ResponseEntity.status(400).body(new ApiResponse("Product not exist"));
            case 2:
               return ResponseEntity.status(400).body(new ApiResponse("Merchant not exist"));
            case 3:
                return ResponseEntity.status(400).body(new ApiResponse("The amount should be positive and more than zero"));
            case 4:
                return ResponseEntity.status(400).body(new ApiResponse("Product not belong to this merchant"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Stock added successfully"));
    }

    @GetMapping("/search-product/{productId}")
    public ResponseEntity<?> searchByProduct(@PathVariable String productId){
        ArrayList<MerchantStock> merchantStocks = merchantStockService.searchByProduct(productId);
        if(merchantStocks == null){
            return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
        }
        if(merchantStocks.isEmpty()){
            return ResponseEntity.status(200).body(new ApiResponse("No merchant sell this product"));
        }
        return ResponseEntity.status(200).body(merchantStocks);
    }

    @GetMapping("/search-merchant/{merchantId}")
    public ResponseEntity<?> searchByMerchant(@PathVariable String merchantId){
        ArrayList<MerchantStock> merchantStocks = merchantStockService.searchByMerchant(merchantId);
        if(merchantStocks == null){
            return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));
        }
        if(merchantStocks.isEmpty()){
            return ResponseEntity.status(200).body(new ApiResponse("This merchant don't sell any product"));
        }
        return ResponseEntity.status(200).body(merchantStocks);
    }

    @GetMapping("/out-of-stock/{merchantId}")
    public ResponseEntity<?> getMerchantOutOfStockProducts(@PathVariable String merchantId){
        ArrayList<MerchantStock> merchantStocks = merchantStockService.getMerchantOutOfStockProducts(merchantId);
        if(merchantStocks == null){
            return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));
        }
        if(merchantStocks.isEmpty()){
            return ResponseEntity.status(200).body(new ApiResponse("There is no product out of stock"));
        }
        return ResponseEntity.status(200).body(merchantStocks);
    }

    @GetMapping("/largest/{productId}")
    public ResponseEntity<?> largestStockOfProduct(@PathVariable String productId){
        MerchantStock merchantStock = merchantStockService.largestStockOfProduct(productId);
        if(merchantStock == null){
            return ResponseEntity.status(400).body(new ApiResponse("Not found"));
        }
        return ResponseEntity.status(200).body(merchantStock);
    }
}
