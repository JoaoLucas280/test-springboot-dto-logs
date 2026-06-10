package com.JoaoLucas.spring_boot_application.dto_joaolucas.controller;

import com.JoaoLucas.spring_boot_application.dto_joaolucas.datadto.CarModelDTO;
import com.JoaoLucas.spring_boot_application.dto_joaolucas.service.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/car")
public class CarController {

    @Autowired
    private CarService service;

    @GetMapping
    public List<CarModelDTO> findAll() {
        return service.findAll();
    }
    @GetMapping("/{id}")
    public CarModelDTO findById(@PathVariable Long id) {
        return service.findById(id);
    }
    @PostMapping
    public CarModelDTO save(@RequestBody CarModelDTO carModel) {
        return service.create(carModel);
    }
    @PutMapping("/{id}")
    public CarModelDTO update(@PathVariable Long id, @RequestBody CarModelDTO carModel) {
        carModel.setId(id);
        return service.update(carModel);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

}
