package fr.fms.dao;

import fr.fms.entities.Article;
import fr.fms.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article,Long> {
    Article getReferenceById(Long id);
    List<Article> findByBrand(String brand);
    List<Article> findByBrandContains(String brand);
    List<Article> findAll();
    List<Article> findByBrandAndPrice(String brand, double price);
    List<Article> findByCategoryId(Long categoryId);
    List<Article> findByBrandContainsAndDescriptionContains(String brand, String description);
    void deleteById(Long Id);
    List<Article> findTop5ByOrderByPriceDesc();




}
