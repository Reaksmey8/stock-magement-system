package co.istad.stockms.mapper;

import co.istad.stockms.dto.supplier.CreateSupplierRequest;
import co.istad.stockms.dto.supplier.SupplierResponse;
import co.istad.stockms.dto.supplier.UpdateSupplierRequest;
import co.istad.stockms.model.Supplier;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface SupplierMapper {

    SupplierResponse toSupplierResponse(Supplier supplier);
    Supplier fromCreateRequest(CreateSupplierRequest createSupplierRequest);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void fromUpdateRequest(UpdateSupplierRequest updateSupplierRequest, @MappingTarget Supplier supplier);
}
