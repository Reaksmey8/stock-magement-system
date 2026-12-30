package co.istad.stockms.service.category;

import co.istad.stockms.dto.category.CategoryResponse;
import co.istad.stockms.dto.category.CreateCategoryRequest;
import co.istad.stockms.dto.category.UpdateCategoryRequest;
import co.istad.stockms.mapper.CategoryMapper;
import co.istad.stockms.model.Category;
import co.istad.stockms.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService{

    private final CategoryRepository repository;
    private final CategoryMapper mapper;

    @Override
    public CategoryResponse updateById(Integer id, UpdateCategoryRequest request) {
        Category category = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Category with id " + id + " not found"));
        if (request.name() != null
                && !request.name().trim().equalsIgnoreCase(category.getName())
                && repository.existsByNameIgnoreCase(request.name().trim())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Category name already exists");
        }
//        map
        mapper.fromUpdateCategoryRequest(request, category);
        if (request.name() != null) {
            category.setName(request.name().trim());
        }

        // Update parentCategory បើមានផ្ញើ parentId មក
        if (request.parentId() != null) {
            if (request.parentId().equals(id)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Category cannot be its own parent");
            }
            Category parent = repository.findById(request.parentId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                            "Parent category with id " + request.parentId() + " not found"));
            category.setParentCategory(parent);
        }

        Category updated = repository.save(category);
        return mapper.toCategoryResponse(updated);
    }

    @Override
    public List<CategoryResponse> filterByName(String name) {
        Sort sort = Sort.by(Sort.Direction.ASC, "name");
        return repository.filterCategories(name, sort)
                .stream()
                .map(mapper::toCategoryResponse)
                .toList();
    }

    @Override
    public void deleteById(Integer id) {
        Category category = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Category with id not found"));
        if(repository.existsByParentCategoryId(id)){
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Cannot delete category that still has sub-categories");
        }
        if(category.getProducts() != null && !category.getProducts().isEmpty()){
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Cannot delete category that is being used by products");
        }
        repository.delete(category);
    }

    @Override
    public CategoryResponse getById(Integer id) {
        Category category = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category id not found"));
        return mapper.toCategoryResponse(category);
    }

    @Override
    public Page<CategoryResponse> getAll(int pageNumber, int pageSize) {
        Sort sort = Sort.by(Sort.Direction.ASC, "name");
        Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);
        return repository.findAll(pageable)
                .map(mapper::toCategoryResponse);
    }

    @Override
    public CategoryResponse createNew(CreateCategoryRequest request) {
        if(repository.existsByNameIgnoreCase(request.name().trim())){
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Category name already exists");
        }
        Category category = mapper.fromCreateCategoryRequest(request);
        category.setName(request.name().trim());
        // if parent id exists need parent category to connect it
        if(request.parentId() != null){
            Category parent = repository.findById(request.parentId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                            "Parent category with id: " + request.parentId() + " not found"));
            category.setParentCategory(parent);
        }
        Category saved = repository.save(category);
        return mapper.toCategoryResponse(saved);
    }
}
