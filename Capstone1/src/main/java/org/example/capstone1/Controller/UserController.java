package org.example.capstone1.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.capstone1.ApiResponse.ApiResponse;
import org.example.capstone1.Model.User;
import org.example.capstone1.Service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.awt.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getUsers(){
        return ResponseEntity.status(200).body(userService.getUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody @Valid User user, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        if(userService.addUser(user)){
            return ResponseEntity.status(200).body(new ApiResponse("User added successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("ID used already"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable String id, @RequestBody @Valid User user,Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        if(userService.updateUser(id,user)){
            return ResponseEntity.status(200).body(new ApiResponse("User updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable String id){
        if(userService.deleteUser(id)){
            return ResponseEntity.status(200).body(new ApiResponse("User deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User not found"));
    }

    @PutMapping("/buy-product/{userId}/{productId}/{merchantId}")
    public ResponseEntity<?> buyProduct(@PathVariable String userId, @PathVariable String productId, @PathVariable String merchantId){
        int result = userService.buyProduct(userId,productId,merchantId);
        switch(result){
            case 1:
                return ResponseEntity.status(400).body(new ApiResponse("User not found"));
            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
            case 3:
                return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));
            case 4:
                return ResponseEntity.status(400).body(new ApiResponse("Merchant don't sell this product"));
            case 5:
                return ResponseEntity.status(400).body(new ApiResponse("Product out of stock"));
            case 6:
                return ResponseEntity.status(400).body(new ApiResponse("Balance lower than price of product"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Buying success"));
    }

    @PutMapping("/reset-password/{id}/{newPassword}")
    public ResponseEntity<?> resetPassword(@PathVariable String id, @PathVariable String newPassword){
        int result = userService.resetPassword(id,newPassword);
        switch(result){
            case 1:
                return ResponseEntity.status(400).body(new ApiResponse("User not found"));
            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("Password should be more than 6 length long"));
            case 3:
                return ResponseEntity.status(400).body(new ApiResponse("Password should contains both characters and digits"));
            case 4:
                return ResponseEntity.status(400).body(new ApiResponse("New password should be different from old password"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Password reset successfully"));
    }

    @PutMapping("/send-gift-card/{senderId}/{receiverId}/{amount}")
    public ResponseEntity<?> sendGiftCard(@PathVariable String senderId, @PathVariable String receiverId, @PathVariable double amount){
        int result = userService.sendGiftCard(senderId,receiverId,amount);
        switch(result){
            case 1:
                return ResponseEntity.status(400).body(new ApiResponse("Sender not found"));
            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("Receiver not found"));
            case 3:
                return ResponseEntity.status(400).body(new ApiResponse("Amount should be positive and more than zero"));
            case 4:
                return ResponseEntity.status(400).body(new ApiResponse("Sender balance less than amount"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Gift card sent successfully"));
    }

    @PutMapping("/promote-user/{requesterId}/{userId}")
    public ResponseEntity<?> promoteUser(@PathVariable String requesterId, @PathVariable String userId){
        int result = userService.promoteUser(requesterId,userId);
        switch(result){
            case 1:
                return ResponseEntity.status(400).body(new ApiResponse("Promotion request user not found"));
            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("Requester is not authorized, not admin"));
            case 3:
                return ResponseEntity.status(400).body(new ApiResponse("User to be promoted not found"));
            case 4:
                return ResponseEntity.status(400).body(new ApiResponse("User is already an admin"));
        }
        return ResponseEntity.status(200).body(new ApiResponse(userId+" promoted to admin successfully"));
    }

    @PutMapping("/change-product-price/{userId}/{productId}/{newPrice}")
    public ResponseEntity<?> changeProductPrice(@PathVariable String userId, @PathVariable String productId, @PathVariable double newPrice){
        int result = userService.changeProductPrice(userId,productId,newPrice);
        switch(result){
            case 1:
                return ResponseEntity.status(400).body(new ApiResponse("User not found"));
            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("Unauthorized action. User not admin"));
            case 3:
                return ResponseEntity.status(400).body(new ApiResponse("New price should be positive and more than zero"));
            case 4:
                return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("product price Changed successfully"));
    }

    @PutMapping("/change-product-category/{userId}/{productId}/{newCategoryId}")
    public ResponseEntity<?> changeProductCategory(@PathVariable String userId, @PathVariable String productId,@PathVariable String newCategoryId){
        int result = userService.changeProductCategory(userId,productId,newCategoryId);
        switch(result){
            case 1:
                return ResponseEntity.status(400).body(new ApiResponse("User not found"));
            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("Unauthorized action. User not admin"));
            case 3:
                return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
            case 4:
                return ResponseEntity.status(400).body(new ApiResponse("Category not found"));
            case 5:
                return ResponseEntity.status(400).body(new ApiResponse("Product already in this category"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Product category changed successfully"));
    }

    @PutMapping("/discount-on-category/{userId}/{categoryId}/{percent}")
    public ResponseEntity<?> discountOnCategory(@PathVariable String userId,@PathVariable String categoryId,@PathVariable int percent){
        int result = userService.discountOnCategory(userId,categoryId,percent);
        switch(result){
            case 1:
                return ResponseEntity.status(400).body(new ApiResponse("User not found"));
            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("Unauthorized action. User not admin"));
            case 3:
                return ResponseEntity.status(400).body(new ApiResponse("Percent should be between 5% to 80%"));
            case 4:
                return ResponseEntity.status(400).body(new ApiResponse("Category not found"));
            case 5:
                return ResponseEntity.status(400).body(new ApiResponse("There is no product in this category to discount"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Discount applied successfully to all products in the category"));
    }
}
