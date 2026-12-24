package co.istad.stockms.repository;

import co.istad.stockms.model.Warehouse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WarehouseRepository extends JpaRepository<Warehouse, UUID> {

    boolean existsByNameIgnoreCase(String name);

}
