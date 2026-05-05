package org.example.capstone1.Service;

import lombok.RequiredArgsConstructor;
import org.example.capstone1.Model.Category;
import org.example.capstone1.Model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final CategoryService categoryService;
    ArrayList<Product> products = new ArrayList<>();

    public ArrayList<Product> getProducts(){
        return products;
    }

    public int addProduct(Product product){
        if(!categoryExists(product.getCategoryId())){
            return 1;
        }
        for(Product productInList:products){
            if(productInList.getId().equals(product.getId())){
                return 2;
            }
        }
        products.add(product);
        return 3;
    }

    public int updateProduct(String id, Product product){
        if(!categoryExists(product.getCategoryId())){
            return 1;
        }
        for(int i=0; i < products.size(); i++){
            if(products.get(i).getId().equals(id)){
                product.setId(id);
                products.set(i,product);
                return 3;
            }
        }
        return 2;
    }

    public boolean deleteProduct(String id){
        for(int i=0; i < products.size(); i++){
            if(products.get(i).getId().equals(id)){
                products.remove(i);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Product> productsByCategory(String categoryId){
        ArrayList<Product> productsOfCategory = new ArrayList<>();
        if(!categoryExists(categoryId)){
            return null;
        }
        for(Product product:products){
            if(product.getCategoryId().equals(categoryId)){
                productsOfCategory.add(product);
            }
        }
        return productsOfCategory;
    }

    public ArrayList<Product> productsInPriceRange(double minPrice, double maxPrice){
        ArrayList<Product> productsInRange = new ArrayList<>();
        if(minPrice < 0 || maxPrice < 0 || minPrice > maxPrice){
            return null;
        }
        for(Product product:products){
            if(product.getPrice() >= minPrice && product.getPrice() <= maxPrice){
                productsInRange.add(product);
            }
        }
        return productsInRange;
    }

    public ArrayList<Product> productsByCategoryAndPriceRange(String categoryId, double minPrice, double maxPrice){
        if(!categoryExists(categoryId) || (minPrice < 0 || maxPrice < 0) ){
            return null;
        }
        ArrayList<Product> productsOfCategoryInRange = new ArrayList<>();
        for(Product product:products){
            if(product.getCategoryId().equals(categoryId) && (product.getPrice() >= minPrice && product.getPrice() <= maxPrice)){
                productsOfCategoryInRange.add(product);
            }
        }
        return productsOfCategoryInRange;
    }

    //method to check if category exist in categories list
    public boolean categoryExists(String categoryId){
        for(Category category: categoryService.categories) {
            if (category.getId().equals(categoryId)) {
                return true;
            }
        }
        return false;
    }
}
