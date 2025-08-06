package org.example.Repository;

import org.example.Entity.Movement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MovementRepository extends JpaRepository<Movement, Long> {
    // JpaRepository provides CRUD, paging, sorting methods already

    // You can add custom query methods here if needed, e.g.:
    // List<Movement> findByMovementType(String movementType);
}
