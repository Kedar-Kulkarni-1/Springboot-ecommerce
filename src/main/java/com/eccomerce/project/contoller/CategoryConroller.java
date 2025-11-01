package com.eccomerce.project.contoller;


import com.eccomerce.project.model.Category;
import com.eccomerce.project.service.CategoryService;
import com.eccomerce.project.service.CategoryServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class CategoryConroller {



    @Autowired
   private CategoryService categoryService;



//    @GetMapping("/public/categories")
    @RequestMapping(value ="/public/categories",method = RequestMethod.GET)
    public ResponseEntity<List<Category> >getCategories() {
        List<Category> allCategories = categoryService.getAllCategories();
        return new ResponseEntity<>(allCategories,HttpStatus.OK);
    }

//    @PostMapping("/public/categories")
@RequestMapping(value ="/public/categories",method = RequestMethod.POST)
    public ResponseEntity<String> createCategory(@RequestBody Category category){
     categoryService.createCategory(category);
        return new ResponseEntity<>("Category added successfully",HttpStatus.CREATED);
    }

    @DeleteMapping("/admin/categories/{categoryId}")
    public ResponseEntity<String> deleteCategory(@PathVariable Long categoryId){
      try{
          String status=categoryService.deleteCategory(categoryId);
//          return ResponseEntity.ok(status);
          return ResponseEntity.status(HttpStatus.OK).body(status);
      } catch (ResponseStatusException e) {
        return  new ResponseEntity<>(e.getReason(),e.getStatusCode());
      }
    }

    @PutMapping("/public/categories/{categoryId}")
    public ResponseEntity<String> updateCategory(@PathVariable Category categoryId,
                                                 @RequestBody Category category){
        try{
             Category saveCategory =categoryService.updateCategory(category, categoryId.getCategoryId());
         return new ResponseEntity<>("Category with categoryId"+ category.getCategoryId(),HttpStatus.OK);

        } catch (ResponseStatusException e) {
            return  new ResponseEntity<>(e.getReason(),e.getStatusCode());
        }
    }
}
