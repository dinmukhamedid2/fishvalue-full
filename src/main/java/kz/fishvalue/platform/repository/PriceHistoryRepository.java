package kz.fishvalue.platform.repository;
import kz.fishvalue.platform.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PriceHistoryRepository extends JpaRepository<PriceHistory, Long> {
    
}
