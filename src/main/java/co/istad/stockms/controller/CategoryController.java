package co.istad.stockms.controller;

import co.istad.stockms.dto.category.CategoryResponse;
import co.istad.stockms.dto.category.CreateCategoryRequest;
import co.istad.stockms.dto.category.UpdateCategoryRequest;
import co.istad.stockms.service.category.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/categories")
public class CategoryController {

    private final CategoryService service;

    @PatchMapping("{id}")
    public CategoryResponse updateById(@PathVariable Integer id,
                                       @RequestBody @Valid UpdateCategoryRequest request){
        return service.updateById(id, request);
    }

    @GetMapping("/filter")
    public List<CategoryResponse> filterByName(@RequestParam String name){
        return service.filterByName(name);
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Integer id){
        service.deleteById(id);
    }

    @GetMapping("{id}")
    public CategoryResponse getById(@PathVariable Integer id){
        return service.getById(id);
    }

    @GetMapping
    public Page<CategoryResponse> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "5") int pageSize){
        return service.getAll(pageNumber, pageSize);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponse createNew(
            @RequestBody @Valid CreateCategoryRequest request){
        return service.createNew(request);
    }

}
