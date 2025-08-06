package org.example.Repository;


import org.example.Entity.Items;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ItemRepository extends JpaRepository<Items, Long> {
    List<Items> findByCategory_CategoryId(Long categoryId);
}

