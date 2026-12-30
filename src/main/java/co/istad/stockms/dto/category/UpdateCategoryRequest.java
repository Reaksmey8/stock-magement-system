package co.istad.stockms.dto.category;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateCategoryRequest(

        @NotBlank(message = "Category name is required")
        @Size(max = 60)
        String name,
        @NotBlank(message = "Icon is required")
        @Size(max = 200)
        String icon,

        Integer parentId

) {
}
