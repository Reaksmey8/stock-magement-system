package co.istad.stockms.dto.warehouse;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateWarehouseRequest(
        @Size(max = 150)
        String name,
        @Size(max = 150)
        String locationAddress,
        @Size(max = 150)
        String locationMap
) {
}
