package com.carsales.repository;
asssa import org.springframework.data.jpa.repository.JpaRepository;
import com.carsales.entity.Car;
public interface CarRepository extends JpaRepository<Car, Long> {
}
