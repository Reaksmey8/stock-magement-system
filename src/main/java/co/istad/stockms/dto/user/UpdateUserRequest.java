package co.istad.stockms.dto.user;

public record UpdateUserRequest(
        String name,
        Boolean isActive
) {
}
