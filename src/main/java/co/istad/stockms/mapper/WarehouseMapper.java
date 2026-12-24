package co.istad.stockms.mapper;

import co.istad.stockms.dto.warehouse.CreateWarehouseRequest;
import co.istad.stockms.dto.warehouse.UpdateWarehouseRequest;
import co.istad.stockms.dto.warehouse.WarehouseResponse;
import co.istad.stockms.model.Warehouse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface WarehouseMapper {

    // DTO -> ENTITY
    WarehouseResponse toWarehouseResponse(Warehouse warehouse);
    Warehouse fromCreateWarehouseRequest(CreateWarehouseRequest createWarehouseRequest);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void fromUpdateWarehouseRequest(UpdateWarehouseRequest request, @MappingTarget Warehouse warehouse);

}
