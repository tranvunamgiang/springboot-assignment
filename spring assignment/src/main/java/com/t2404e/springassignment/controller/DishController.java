package com.t2404e.springassignment.controller;

import com.t2404e.springassignment.entity.Category;
import com.t2404e.springassignment.entity.Dish;
import com.t2404e.springassignment.service.CategoryService;
import com.t2404e.springassignment.service.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "api/v1/dishes")
public class DishController {

    @Autowired
    private DishService dishService;

    @RequestMapping(method = RequestMethod.GET)
    public Page<Dish> getAll(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int limit
    ) {
        // validate
        Page<Dish> dishes = dishService.findAll(keyword, categoryId, status, minPrice, maxPrice, sortBy, sortDir, page, limit);
        return dishes;
    }

    @RequestMapping(method = RequestMethod.GET, path = "generate-seed")
    public String generateSeedData(){
        dishService.generateSeedData();
        return "DONE";
    }
    @RequestMapping(method = RequestMethod.GET, path = "/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {
        Dish dish = dishService.findById(id);
        if (dish == null) {
            return ResponseEntity.status(404).body("Không tìm thấy món ăn với id = " + id);
        }
        return ResponseEntity.ok(dish);
    }
    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<?> createDish(@RequestBody Dish newDish) {
        try {
            // CategoryId được gửi trong JSON -> ta tách ra để truyền vào Service
            Long categoryId = (newDish.getCategory() != null)
                    ? newDish.getCategory().getId()
                    : null;

            Dish createdDish = dishService.createDish(newDish, categoryId);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdDish);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Lỗi server: " + e.getMessage());
        }
    }


}
