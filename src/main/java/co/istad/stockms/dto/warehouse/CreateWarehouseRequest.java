package co.istad.stockms.dto.warehouse;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateWarehouseRequest(
        @NotBlank(message = "Name is required")
        @Size(min = 2, max = 150)
        String name,
        @NotBlank(message = "Location address is required")
        @Size(min = 2, max = 150)
        String locationAddress,
        @NotBlank(message = "Location map is required")
        @Size(min = 2, max = 150)
        String locationMap
) {
}
