package org.example.capstone1.Service;

import org.example.capstone1.Model.Category;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CategoryService {

    ArrayList<Category> categories = new ArrayList<>();

    public ArrayList<Category> getCategories(){
        return categories;
    }

    public boolean addCategory(Category newCategory){
        for(Category category: categories){
            if(category.getId().equals(newCategory.getId())){
                return false;
            }
        }
        categories.add(newCategory);
        return true;
    }

    public boolean updateCategory(String id, Category category){
        for(int i=0; i< categories.size(); i++){
            if(categories.get(i).getId().equals(id)){
                category.setId(id);
                categories.set(i, category);
                return true;
            }
        }
        return false;
    }

    public boolean deleteCategory(String id){
        for(int i=0; i<categories.size(); i++){
            if(categories.get(i).getId().equals(id)){
                categories.remove(i);
                return true;
            }
        }
        return false;
    }

}
