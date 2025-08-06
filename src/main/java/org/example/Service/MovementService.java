package org.example.Service;

import org.example.Entity.Movement;
import org.example.Repository.MovementRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovementService {

    private final MovementRepository movementRepository;

    public MovementService(MovementRepository movementRepository) {
        this.movementRepository = movementRepository;
    }

    public List<Movement> getAllMovements() {
        return movementRepository.findAll();
    }

    public Movement saveMovement(Movement movement) {
        return movementRepository.save(movement);
    }

    public Movement getMovementById(Long id) {
        return movementRepository.findById(id).orElse(null);
    }

    public void deleteMovement(Long id) {
        movementRepository.deleteById(id);
    }

    // Add other methods as needed
}
