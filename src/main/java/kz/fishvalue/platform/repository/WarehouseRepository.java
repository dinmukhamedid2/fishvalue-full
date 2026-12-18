package kz.fishvalue.platform.repository;
import kz.fishvalue.platform.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface WarehouseRepository extends JpaRepository<Warehouse, Long> {
    List<Warehouse> findBySupplierId(Long supplierId);
}
