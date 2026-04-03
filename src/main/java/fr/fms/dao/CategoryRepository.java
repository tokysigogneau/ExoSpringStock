package fr.fms.dao;

import fr.fms.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category,Long> {
    Category getReferenceById(Long id);
    List<Category> findAll();
    List<Category> findAllByOrderByNameAsc();
    List<Category> findAllByOrderByNameDesc();
    void deleteById(Long id);

}
