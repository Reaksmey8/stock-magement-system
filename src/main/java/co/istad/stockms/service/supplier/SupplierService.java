package co.istad.stockms.service.supplier;

import co.istad.stockms.dto.supplier.CreateSupplierRequest;
import co.istad.stockms.dto.supplier.SupplierResponse;
import co.istad.stockms.dto.supplier.UpdateSupplierRequest;
import org.springframework.data.domain.Page;

import java.util.UUID;

public interface SupplierService{

    SupplierResponse createNew(CreateSupplierRequest createSupplierRequest);
    Page<SupplierResponse> getAll(int pageNumber, int pageSize);
    SupplierResponse getById(UUID id);
    void deleteById(UUID id);
    SupplierResponse updateById(UUID id, UpdateSupplierRequest updateSupplierRequest);

}
