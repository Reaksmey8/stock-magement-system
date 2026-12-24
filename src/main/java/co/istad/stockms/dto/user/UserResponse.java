package co.istad.stockms.dto.user;

import java.util.UUID;

public record UserResponse(
        UUID id,
        String name,
        Boolean isActive
) {
}
