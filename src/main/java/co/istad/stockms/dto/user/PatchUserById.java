package co.istad.stockms.dto.user;

public record PatchUserById(
        String name,
        String password,
        Boolean isActive

) {
}
