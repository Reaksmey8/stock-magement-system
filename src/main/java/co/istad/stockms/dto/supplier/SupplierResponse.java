package co.istad.stockms.dto.supplier;

import java.time.Instant;
import java.util.UUID;

public record SupplierResponse(
    UUID id,
    String name,
    String phoneNumber,
    String email,
    String address,
    Instant createdAt,
    Instant updatedAt
) {
}
