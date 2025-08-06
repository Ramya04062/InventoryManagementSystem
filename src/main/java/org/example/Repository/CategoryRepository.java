package org.example.Repository;


import org.example.Entity.Category;
import org.example.Projection.CategoryItemCountProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    @Query("""
       SELECT c.categoryId AS categoryId, c.name AS name, c.description AS description, COUNT(i) AS itemCount
       FROM Category c LEFT JOIN Items i ON i.category = c
       GROUP BY c.categoryId, c.name, c.description
       ORDER BY c.name
    """)
    List<CategoryItemCountProjection> findCategoriesWithItemCount();
}
