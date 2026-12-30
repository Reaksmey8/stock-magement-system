package co.istad.stockms.dto.category;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateCategoryRequest(

        @NotBlank(message = "Category name is required")
        @Size(max = 50)
        String name,

        @NotBlank(message = "Category icon is required")
        @Size(max = 200)
        String icon,
        // Can be null if it as a Parent Category
        Integer parentId

) {
}
