package co.istad.stockms.controller;

import co.istad.stockms.dto.supplier.CreateSupplierRequest;
import co.istad.stockms.dto.supplier.SupplierResponse;
import co.istad.stockms.dto.supplier.UpdateSupplierRequest;
import co.istad.stockms.service.supplier.SupplierService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/suppliers")
@RequiredArgsConstructor
public class SupplierController {

    private final SupplierService supplierService;

    @PatchMapping("{id}")
    public SupplierResponse updatedById(
            @PathVariable UUID id,
            @RequestBody @Valid UpdateSupplierRequest request){
        return supplierService.updateById(id, request);
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable UUID id){
        supplierService.deleteById(id);
    }

    @GetMapping("{id}")
    public SupplierResponse getById(@PathVariable UUID id){
        return supplierService.getById(id);
    }

    @GetMapping
    public Page<SupplierResponse> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "5") int pageSize){
        return supplierService.getAll(pageNumber, pageSize);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SupplierResponse createNew(
            @RequestBody @Valid CreateSupplierRequest createSupplierRequest){
        return supplierService.createNew(createSupplierRequest);
    }



}
