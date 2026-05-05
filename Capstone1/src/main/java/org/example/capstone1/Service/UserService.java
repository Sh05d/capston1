package org.example.capstone1.Service;

import lombok.RequiredArgsConstructor;
import org.example.capstone1.Model.MerchantStock;
import org.example.capstone1.Model.Product;
import org.example.capstone1.Model.User;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class UserService {

    private final MerchantStockService merchantStockService;
    private final ProductService productService;
    ArrayList<User> users = new ArrayList<>();

    public ArrayList<User> getUsers(){
        return users;
    }

    public boolean addUser(User user){
        for(User userInList: users){
            if(userInList.getId().equals(user.getId())){
                return false;
            }
        }
        users.add(user);
        return true;
    }

    public boolean updateUser(String id, User user){
        for(int i=0; i< users.size(); i++){
            if(users.get(i).getId().equals(id)){
                user.setId(id);
                users.set(i,user);
                return true;
            }
        }
        return false;
    }

    public boolean deleteUser(String id){
        for(int i=0; i< users.size(); i++){
            if(users.get(i).getId().equals(id)){
                users.remove(i);
                return true;
            }
        }
        return false;
    }

    public int buyProduct(String userId, String productId, String merchantId){
        User user = null;
        for(User userInList: users){
            if(userInList.getId().equals(userId)){
                user = userInList;
                break;
            }
        }
        //check user exist
        if(user == null){
            return 1;
        }
        //check product exist
        if(!merchantStockService.productExists(productId)){
            return 2;
        }
        //check merchant exist
        if (!merchantStockService.merchantExists(merchantId)){
            return 3;
        }
        //check if product id and merchant belong to same merchant stock
        MerchantStock merchantStock = null;
        for(MerchantStock merchantStockInList: merchantStockService.merchantStocks){
            if(merchantStockInList.getProductId().equals(productId) && merchantStockInList.getMerchantId().equals(merchantId)){
                merchantStock = merchantStockInList;
                break;
            }
        }
        //if product exist and merchant exist but in different merchant stock
        if(merchantStock == null){
            return 4;
        }
        //check stock
        if(merchantStock.getStock() == 0){
            return 5;
        }
        //price of product
        double price =0;
        for(Product product: productService.products){
            if(product.getId().equals(productId)){
                price = product.getPrice();
                break;
            }
        }
        //check user balance if lees than product price
        if(user.getBalance()< price){
            return 6;
        }
        //deduct the price from user balance
        user.setBalance(user.getBalance()-price);
        //reduce stock
        merchantStock.setStock(merchantStock.getStock()-1);
        return 7;
    }

    public int resetPassword(String id, String newPassword){
        User user = null;
        for(User userInList: users){
            if(userInList.getId().equals(id)){
                user = userInList;
            }
        }
        if(user == null){
            return 1;
        }
        if(newPassword.length() <= 6){
            return 2;
        }
        if (!newPassword.matches("^(?=.*\\d)(?=.*[a-zA-Z])\\S{7,}$")) {
            return 3;
        }
        if(user.getPassword().equals(newPassword)){
            return 4;
        }
        user.setPassword(newPassword);
        return 5;
    }

    public int sendGiftCard(String senderId, String receiverId, double amount){
        User receiver = null;
        User sender = null;
        for(User user: users){
            if(user.getId().equals(senderId)){
                sender = user;
            }
            if(user.getId().equals(receiverId)){
                receiver = user;
            }
        }
        if(sender == null){
            return 1;
        }
        if(receiver == null){
            return 2;
        }
        if(amount <= 0){
            return 3;
        }
        if(sender.getBalance()< amount){
            return 4;
        }
        sender.setBalance(sender.getBalance()-amount);
        receiver.setBalance(receiver.getBalance()+amount);
        return 5;
    }

    public int promoteUser(String requesterId, String userId){
        User requester = null;
        User user = null;
        for(User userInList: users){
            if(userInList.getId().equals(requesterId)){
                requester = userInList;
            }
            if(userInList.getId().equals(userId)){
                user = userInList;
            }
        }
        if(requester == null){
            return 1;
        }
        if(requester.getRole().equalsIgnoreCase("customer")){
            return 2;
        }
        if(user == null){
            return 3;
        }
        if(user.getRole().equalsIgnoreCase("admin")){
            return 4;
        }
        user.setRole("Admin");
        return 5;
    }

    public int changeProductPrice(String userId,String productId, double newPrice){
        User user = null;
        for(User userInList: users){
            if(userInList.getId().equals(userId)){
                user = userInList;
                break;
            }
        }
        if(user == null){
            return 1;
        }
        if(user.getRole().equalsIgnoreCase("customer")){
            return 2;
        }
        if(newPrice <= 0){
            return 3;
        }
        Product product = null;
        for(Product productInList: productService.products){
            if(productInList.getId().equals(productId)){
                product = productInList;
            }
        }
        if(product == null){
            return 4;
        }
        product.setPrice(newPrice);
        return 5;
    }

    public int changeProductCategory(String userId, String productId, String newCategoryId){
        User user = null;
        for(User userInList: users){
            if(userInList.getId().equals(userId)){
                user = userInList;
                break;
            }
        }
        if(user == null){
            return 1;
        }
        if(user.getRole().equalsIgnoreCase("Customer")){
            return 2;
        }
        Product product = null;
        for(Product productInList: productService.products){
            if(productInList.getId().equals(productId)){
                product = productInList;
                break;
            }
        }
        if(product == null){
            return 3;
        }
        if(!productService.categoryExists(newCategoryId)){
           return 4;
        }
        if(product.getCategoryId().equals(newCategoryId)){
            return 5;
        }
        product.setCategoryId(newCategoryId);
        return 6;
    }

    public int discountOnCategory(String userId, String categoryId, int percent){
        User user = null;
        for(User userInList: users){
            if(userInList.getId().equals(userId)){
                user = userInList;
                break;
            }
        }
        if(user == null){
            return 1;
        }
        if(user.getRole().equalsIgnoreCase("Customer")){
            return 2;
        }
        if(percent < 5 || percent > 80){
            return 3;
        }
        if(!productService.categoryExists(categoryId)){
          return 4;
        }
        boolean isProductExist = false;
        for(Product product: productService.products){
            if(product.getCategoryId().equals(categoryId)){
                product.setPrice(product.getPrice() - (product.getPrice() * (percent/100.0)));
                isProductExist = true;
            }
        }
        if(!isProductExist){
            return 5;
        }
        return 6;
    }
}
