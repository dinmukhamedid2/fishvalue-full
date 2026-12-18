package kz.fishvalue.platform.repository;
import kz.fishvalue.platform.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CategoryRepository extends JpaRepository<Category, Integer> {
    
}
