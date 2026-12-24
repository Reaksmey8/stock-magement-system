package co.istad.stockms.dto.warehouse;

import java.time.Instant;
import java.util.UUID;

public record WarehouseResponse(
        UUID id,
        String name,
        String locationAddress,
        String locationMap,
        Instant createdAt,
        Instant updatedAt
) {
}
