package co.istad.stockms.service.supplier;

import co.istad.stockms.dto.supplier.CreateSupplierRequest;
import co.istad.stockms.dto.supplier.SupplierResponse;
import co.istad.stockms.dto.supplier.UpdateSupplierRequest;
import co.istad.stockms.mapper.SupplierMapper;
import co.istad.stockms.model.Supplier;
import co.istad.stockms.repository.SupplierRepository;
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
public class SupplierServiceImpl implements SupplierService{

    private final SupplierRepository supplierRepository;
    private final SupplierMapper supplierMapper;

    @Override
    public SupplierResponse updateById(UUID id, UpdateSupplierRequest updateSupplierRequest) {
        Supplier updateSupplier = supplierRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Supplier id not found"));

        supplierMapper.fromUpdateRequest(updateSupplierRequest, updateSupplier);

        updateSupplier.setUpdatedAt(Instant.now());
        Supplier saveUpdated = supplierRepository.save(updateSupplier);

        return supplierMapper.toSupplierResponse(saveUpdated);

    }

    @Override
    public void deleteById(UUID id) {
        Supplier deletedSupplier = supplierRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Supplier with id not found"));
        supplierRepository.delete(deletedSupplier);
    }

    @Override
    public SupplierResponse getById(UUID id) {
        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Supplier with id: " + id + " not found"));

        return supplierMapper.toSupplierResponse(supplier);
    }

    @Override
    public Page<SupplierResponse> getAll(int pageNumber, int pageSize) {
        Sort sort = Sort.by(Sort.Direction.ASC, "name");
        Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);

        return supplierRepository.findAll(pageable)
                .map(supplierMapper::toSupplierResponse);

    }

    @Override
    public SupplierResponse createNew(CreateSupplierRequest createSupplierRequest) {
        // validation
        if(supplierRepository.existsByNameIgnoreCase(createSupplierRequest.name())){
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Supplier name already exists");
        }
        if(supplierRepository.existsByPhoneNumber(createSupplierRequest.phoneNumber())){
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Phone number already exists");
        }
        if(supplierRepository.existsByEmailIgnoreCase(createSupplierRequest.email())){
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Email already exists");
        }

        Supplier supplier = supplierMapper.fromCreateRequest(createSupplierRequest);
        supplier.setCreatedAt(Instant.now());
        Supplier createSupplier = supplierRepository.save(supplier);
        return supplierMapper.toSupplierResponse(createSupplier);
    }
}
