package kz.fishvalue.platform.repository;
import kz.fishvalue.platform.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface DeliveryRepository extends JpaRepository<Delivery, Long> {
    Optional<Delivery> findByOrderId(Long orderId);
}
