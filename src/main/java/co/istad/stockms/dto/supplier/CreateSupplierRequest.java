package co.istad.stockms.dto.supplier;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateSupplierRequest(
        @NotBlank(message = "Name is required")
        @Size(min = 2, max = 50)
        String name,

        @NotBlank(message = "Phone number is required")
        @Size(max = 12)
        String phoneNumber,

        @NotBlank(message = "Email is required")
        @Email
        @Size(max = 50)
        String email,

        @Size(max = 100)
        String address
) {
}
