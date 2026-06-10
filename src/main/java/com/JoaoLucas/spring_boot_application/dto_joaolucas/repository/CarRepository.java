package com.JoaoLucas.spring_boot_application.dto_joaolucas.repository;


import com.JoaoLucas.spring_boot_application.dto_joaolucas.model.CarModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarRepository extends JpaRepository<CarModel, Long> {
}
