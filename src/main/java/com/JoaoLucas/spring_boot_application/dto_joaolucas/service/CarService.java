package com.JoaoLucas.spring_boot_application.dto_joaolucas.service;

import com.JoaoLucas.spring_boot_application.dto_joaolucas.datadto.CarModelDTO;
import com.JoaoLucas.spring_boot_application.dto_joaolucas.mapper.ObjectMapper;
import com.JoaoLucas.spring_boot_application.dto_joaolucas.model.CarModel;
import com.JoaoLucas.spring_boot_application.dto_joaolucas.repository.CarRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CarService {

    private static Logger logger = LoggerFactory.getLogger(CarService.class);
    private static AtomicLong counter = new AtomicLong();

    @Autowired
    private CarRepository carRepository;

    public List<CarModelDTO> findAll() {
        logger.info("Finding All Cars");
        return ObjectMapper.mapListObjects(carRepository.findAll(),  CarModelDTO.class);
    }

    public CarModelDTO findById(Long id) {
        logger.info("Finding Car with id: {}", id);
        var entity = carRepository.findById(id).orElseThrow
                (() -> new IllegalArgumentException("Car not found with id: " + id));
        return ObjectMapper.map(entity, CarModelDTO.class);
    }

    public CarModelDTO create(CarModelDTO car) {
        logger.info("Creating new car with id: {}", car.getId());
        var entity = ObjectMapper.map(car, CarModel.class);
        var saved = carRepository.save(entity);
        var dto = ObjectMapper.map(saved, CarModelDTO.class);
        dto.setId(saved.getId());
        return dto;
    }

    public CarModelDTO update(CarModelDTO car) {
        logger.info("Updating car with id: {}", car.getId());
        CarModel entity = carRepository.findById(car.getId()).orElseThrow
                (() -> new IllegalArgumentException("Car not found with id: " + car.getId()));
        entity.setModel(car.getModel());
        entity.setColor(car.getColor());
        return ObjectMapper.map(carRepository.save(entity), CarModelDTO.class);
    }

    public void delete(Long id) {
        logger.info("Deleting car with id: {}", id);
        CarModel entity = carRepository.findById(id).orElseThrow
                (() -> new IllegalArgumentException("Car not found with id: " + id));
        carRepository.delete(entity);
    }

    public CarModelDTO mockCarModel(CarModelDTO car) {
        logger.info("Mocking car");
        CarModelDTO entity = new CarModelDTO();

        entity.setId(counter.incrementAndGet());
        entity.setModel(car.getModel());
        entity.setColor(car.getColor());
        return entity;

    }
}

