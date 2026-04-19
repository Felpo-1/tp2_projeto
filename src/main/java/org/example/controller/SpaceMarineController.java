package org.example.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import org.example.model.SpaceMarine;
import org.example.service.SpaceMarineService;

@RestController
@RequestMapping("/marines")
public class SpaceMarineController {

    private final SpaceMarineService service;

    public SpaceMarineController(SpaceMarineService service) {
        this.service = service;
    }

    @GetMapping
    public List<SpaceMarine> getAllMarines() {
        return service.listMarines();
    }

    @PostMapping
    public SpaceMarine recruitMarine(@RequestBody SpaceMarine marine) {
        return service.recruit(marine);
    }
    
    @DeleteMapping("/{id}")
    public void deleteMarine(@PathVariable Long id) {
        service.delete(id);
    }
}
