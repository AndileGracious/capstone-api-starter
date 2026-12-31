package org.yearup.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.yearup.models.Category;
import org.yearup.models.Product;
import org.yearup.service.CategoryService;
import org.yearup.service.ProductService;

import java.util.List;



@RestController
@RequestMapping("categories")
@CrossOrigin
public class CategoriesController
{
    private CategoryService categoryService;
    private ProductService productService;


    // Autowired constructor to inject the categoryService and productService

@Autowired
    public CategoriesController(CategoryService categoryService, ProductService productService) {
        this.categoryService = categoryService;
        this.productService = productService;
    }


    @GetMapping
    public List<Category> getAll()
    {
        //to find and return all categories
        return categoryService.getAllCategories();
    }


    @GetMapping("{id}")
    public ResponseEntity<Category>getById(@PathVariable int id)
    {
        //to get the category by id
        Category category = categoryService.getById(id);
        if (category == null)
        {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(category);
    }


    @GetMapping("{categoryId}/products")
    public List<Product> getProductsById(@PathVariable int categoryId)
    {
        //to get a list of product by categoryId
        return productService.listByCategoryId(categoryId);
    }


    // add preAuthorize to ensure that only an ADMIN can call this function

    @PostMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Category> addCategory(@RequestBody Category category)
    {
        // insert the category and return it with status 201 Created

        Category newCategory = categoryService.create(category);
        return new ResponseEntity<>(newCategory, HttpStatus.CREATED);
    }

    // to call this method with categoryId
    // add PreAuthorize to ensure that only an ADMIN can call this function

    @PutMapping("{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public Category updateCategory(@PathVariable int id, @RequestBody Category category)
    {
        // update the category by id and return the updated category (200 OK)
        categoryService.update(id, category);
        return categoryService.getById(id);
    }


    // delete category using the id
    // add PreAuthorize to ensure that only an ADMIN can call this function

    @DeleteMapping("{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteCategory(@PathVariable int id)
    {
        // delete the category by id and return status 204 No Content
        categoryService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
