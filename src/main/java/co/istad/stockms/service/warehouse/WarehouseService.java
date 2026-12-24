package co.istad.stockms.service.warehouse;

import co.istad.stockms.dto.warehouse.CreateWarehouseRequest;
import co.istad.stockms.dto.warehouse.UpdateWarehouseRequest;
import co.istad.stockms.dto.warehouse.WarehouseResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;

import java.util.UUID;

public interface WarehouseService {

    WarehouseResponse updateById(UUID id, @Valid UpdateWarehouseRequest request);
    void deleteById(UUID id);
    Page<WarehouseResponse> getAll(int pageNumber, int pageSize);
    WarehouseResponse getById(UUID id);
    WarehouseResponse createNew(CreateWarehouseRequest request);



}
