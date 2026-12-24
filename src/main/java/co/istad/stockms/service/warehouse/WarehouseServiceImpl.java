package co.istad.stockms.service.warehouse;

import co.istad.stockms.dto.warehouse.CreateWarehouseRequest;
import co.istad.stockms.dto.warehouse.UpdateWarehouseRequest;
import co.istad.stockms.dto.warehouse.WarehouseResponse;
import co.istad.stockms.mapper.WarehouseMapper;
import co.istad.stockms.model.Warehouse;
import co.istad.stockms.repository.WarehouseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WarehouseServiceImpl implements WarehouseService {

    private final WarehouseRepository warehouseRepository;
    private final WarehouseMapper mapper;

    @Override
    public WarehouseResponse updateById(UUID id, UpdateWarehouseRequest request) {
        // check exists with id
        Warehouse warehouse = warehouseRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Warehouse with id + " + id + " not found"));

        mapper.fromUpdateWarehouseRequest(request, warehouse);
        warehouse.setUpdatedAt(Instant.now());

        Warehouse updatedSave = warehouseRepository.save(warehouse);
        return mapper.toWarehouseResponse(updatedSave);
    }

    @Override
    public void deleteById(UUID id) {
        Warehouse warehouse = warehouseRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Warehouse with id + " + id + " not found"));

        warehouseRepository.delete(warehouse);
    }

    @Override
    public Page<WarehouseResponse> getAll(int pageNumber, int pageSize) {
        Sort sort = Sort.by(Sort.Direction.ASC, "name");
        Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);
        return warehouseRepository.findAll(pageable)
                .map(mapper::toWarehouseResponse);
    }

    @Override
    public WarehouseResponse getById(UUID id) {
        // check id exist or not
        Warehouse warehouse = warehouseRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Warehouse with id + " + id + " not found"));

        return mapper.toWarehouseResponse(warehouse);
    }

    @Override
    public WarehouseResponse createNew(CreateWarehouseRequest request) {
        // Validate exists name
        if (warehouseRepository.existsByNameIgnoreCase(request.name())){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Name warehouse not found");
        }
        // TODO:
        Warehouse warehouse = mapper.fromCreateWarehouseRequest(request);
        warehouse.setCreatedAt(Instant.now());
        Warehouse createWarehouse = warehouseRepository.save(warehouse);
        return mapper.toWarehouseResponse(createWarehouse);
    }
}
