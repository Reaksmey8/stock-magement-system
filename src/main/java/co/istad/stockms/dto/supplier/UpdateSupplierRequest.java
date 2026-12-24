package co.istad.stockms.dto.supplier;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public record UpdateSupplierRequest(

        @Size(max = 100)
        String name,
        @Size(max = 15)
        String phoneNumber,
        @Email
        @Size(max = 50)
        String email,
        @Size(max = 100)
        String address

) {
}
