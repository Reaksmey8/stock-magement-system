package co.istad.stockms.dto.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateUserRequest(

        @NotBlank(message = "name is required")
        @Size(min = 2, max = 50)
        String name,

        @NotBlank(message = "username is required")
        @Size(min = 2, max = 150)
        String username,

        @NotBlank(message = "password is required")
        @Size(min = 12, max = 50)
        String password,

        @NotBlank(message = "confirm password is required")
        String confirmPassword

) {
}
