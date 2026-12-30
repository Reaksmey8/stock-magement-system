package co.istad.stockms.service.category;

import co.istad.stockms.dto.category.CategoryResponse;
import co.istad.stockms.dto.category.CreateCategoryRequest;
import co.istad.stockms.dto.category.UpdateCategoryRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;

import java.util.List;

public interface CategoryService {

    CategoryResponse createNew(CreateCategoryRequest request);
    Page<CategoryResponse> getAll(int pageNumber, int pageSize);
    CategoryResponse getById(Integer id);
    void deleteById(Integer id);
//    filter by name
    List<CategoryResponse> filterByName(String name);
//    update by id
    CategoryResponse updateById(Integer id, @Valid UpdateCategoryRequest request);
}
