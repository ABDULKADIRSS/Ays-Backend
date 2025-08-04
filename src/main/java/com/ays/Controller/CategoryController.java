package com.ays.Controller;

import java.util.List;

import com.ays.Dto.DtoCategory;
import com.ays.Services.ICategoryService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// JSON veri döneceğimiz için @RestController kullandık
@RestController
@RequiredArgsConstructor
@RequestMapping("/rest/api/ays/category")
public class CategoryController {

    private final ICategoryService categoryService;

    @GetMapping("/find/{id}")
    public ResponseEntity<DtoCategory> getCategoryById(@PathVariable Long id) {
        DtoCategory category = categoryService.findById(id);
        return ResponseEntity.ok(category);
    }

    @GetMapping("/AllCategories")
    public ResponseEntity<List<DtoCategory>> getAllCategories() {
        List<DtoCategory> categories = categoryService.findAll();
        return ResponseEntity.ok(categories);
    }
}
