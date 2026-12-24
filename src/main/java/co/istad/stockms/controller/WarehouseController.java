package co.istad.stockms.controller;

import co.istad.stockms.dto.warehouse.CreateWarehouseRequest;
import co.istad.stockms.dto.warehouse.UpdateWarehouseRequest;
import co.istad.stockms.dto.warehouse.WarehouseResponse;
import co.istad.stockms.service.warehouse.WarehouseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/warehouses")
public class WarehouseController {

    private final WarehouseService service;

    @PatchMapping("{id}")
    public WarehouseResponse updateById(
            @PathVariable UUID id,
            @RequestBody @Valid UpdateWarehouseRequest request){
        return service.updateById(id,request);
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable UUID id){
        service.deleteById(id);
    }

    @GetMapping
    public Page<WarehouseResponse> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "5") int pageSize){
        return service.getAll(pageNumber, pageSize);
    }

    @GetMapping("{id}")
    public WarehouseResponse getById(@PathVariable UUID id){
        return service.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public WarehouseResponse createNew(
            @RequestBody @Valid CreateWarehouseRequest request){
        return service.createNew(request);
    }

}
