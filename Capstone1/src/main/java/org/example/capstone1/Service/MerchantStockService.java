package org.example.capstone1.Service;

import lombok.RequiredArgsConstructor;
import org.example.capstone1.Model.Merchant;
import org.example.capstone1.Model.MerchantStock;
import org.example.capstone1.Model.Product;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class MerchantStockService {

    private final ProductService productService;
    private final MerchantService merchantService;
    ArrayList<MerchantStock> merchantStocks = new ArrayList<>();

    public ArrayList<MerchantStock> getMerchantStocks(){
        return merchantStocks;
    }

    public int addMerchantStock(MerchantStock merchantStock){
        if(!productExists(merchantStock.getProductId())){
            return 1;
        }
        if(!merchantExists(merchantStock.getMerchantId())){
            return 2;
        }
        if(merchantStock.getStock() <= 10){
            return 3;
        }
        for(MerchantStock merchantStockInList: merchantStocks){
            if(merchantStockInList.getId().equals(merchantStock.getId())){
                return 4;
            }
        }
        merchantStocks.add(merchantStock);
        return 5;
    }

    public int updateMerchantStock(String id, MerchantStock merchantStock){
        if(!productExists(merchantStock.getProductId())){
            return 1;
        }
        if(!merchantExists(merchantStock.getMerchantId())){
            return 2;
        }
        for(int i=0; i< merchantStocks.size(); i++){
            if(merchantStocks.get(i).getId().equals(id)){
                merchantStock.setId(id);
                merchantStocks.set(i,merchantStock);
                return 4;
            }
        }
        return 3;
    }

    public boolean deleteMerchantStock(String id){
        for(int i=0; i< merchantStocks.size(); i++){
            if(merchantStocks.get(i).getId().equals(id)){
                merchantStocks.remove(i);
                return true;
            }
        }
        return false;
    }

    public int addStock(String productId, String merchantId, int amount){
        //check exist in products list
        if(!productExists(productId)){
            return 1;
        }
        //check exists in merchants list
        if(!merchantExists(merchantId)){
            return 2;
        }
        //check if amount valid
        if(amount <= 0){
            return 3;
        }
        //check if product id and merchant belong to same merchant stock
        for(MerchantStock merchantStock: merchantStocks){
            if(merchantStock.getProductId().equals(productId) && merchantStock.getMerchantId().equals(merchantId)){
                merchantStock.setStock(merchantStock.getStock()+amount);
                return 5;
            }
        }
        return 4;
    }

    public ArrayList<MerchantStock> searchByProduct(String productId){
        if(!productExists(productId)){
            return null;
        }
        ArrayList<MerchantStock> merchantStockForProduct = new ArrayList<>();
        for(MerchantStock merchantStock: merchantStocks){
            if(merchantStock.getProductId().equals(productId)){
                merchantStockForProduct.add(merchantStock);
            }
        }
        return merchantStockForProduct;
    }

    public ArrayList<MerchantStock> searchByMerchant(String merchantId){
        if(!merchantExists(merchantId)){
            return null;
        }
        ArrayList<MerchantStock> merchantStocksForMerchant = new ArrayList<>();
        for(MerchantStock merchantStock: merchantStocks){
            if(merchantStock.getMerchantId().equals(merchantId)){
                merchantStocksForMerchant.add(merchantStock);
            }
        }
        return merchantStocksForMerchant;
    }

    public ArrayList<MerchantStock> getMerchantOutOfStockProducts(String merchantId){
        if(!merchantExists(merchantId)){
            return null;
        }
        ArrayList<MerchantStock> outOfStock = new ArrayList<>();
        for(MerchantStock merchantStock: merchantStocks){
            if(merchantStock.getMerchantId().equals(merchantId) && merchantStock.getStock() == 0){
                outOfStock.add(merchantStock);
            }
        }
        return outOfStock;
    }

    public MerchantStock largestStockOfProduct(String productId){
        int largeStock = 0;
        MerchantStock merchantLargestStock = null;
        for(MerchantStock merchantStock: merchantStocks){
            if(merchantStock.getProductId().equals(productId) && merchantStock.getStock() > largeStock){
                largeStock = merchantStock.getStock();
                merchantLargestStock = merchantStock;

            }
        }
        return merchantLargestStock;
    }

    //Check if product exists in products list
    public boolean productExists(String productId){
        for(Product product: productService.products){
            if(product.getId().equals(productId)){
                return true;
            }
        }
        return false;
    }

    //Check if merchant exists in merchants list
    public boolean merchantExists(String merchantId){
        for(Merchant merchant: merchantService.merchants){
            if(merchant.getId().equals(merchantId)){
                return true;
            }
        }
        return false;
    }
}
