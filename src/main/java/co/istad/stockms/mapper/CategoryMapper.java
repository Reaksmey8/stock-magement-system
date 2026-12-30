package co.istad.stockms.mapper;

import co.istad.stockms.dto.category.CategoryResponse;
import co.istad.stockms.dto.category.CreateCategoryRequest;
import co.istad.stockms.dto.category.UpdateCategoryRequest;
import co.istad.stockms.model.Category;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    @Mapping(source = "parentCategory.id", target = "parentId")
    @Mapping(source = "parentCategory.name", target = "parentName")
    CategoryResponse toCategoryResponse(Category category);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "parentCategory", ignore = true)
    @Mapping(target = "products", ignore = true)
    Category fromCreateCategoryRequest(CreateCategoryRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "parentCategory", ignore = true)
    @Mapping(target = "products", ignore = true)
    void fromUpdateCategoryRequest(UpdateCategoryRequest request, @MappingTarget Category category);

}
