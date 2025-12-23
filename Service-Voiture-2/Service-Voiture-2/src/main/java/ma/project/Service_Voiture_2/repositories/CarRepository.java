package ma.project.Service_Voiture_2.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import ma.project.Service_Voiture_2.entities.Car;

import java.util.List;

public interface CarRepository extends JpaRepository<Car, Long> {
    List<Car> findByClientId(Long clientId);
}