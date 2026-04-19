package org.example.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.example.model.SpaceMarine;
import org.example.repository.SpaceMarineRepository;

@Service
public class SpaceMarineService {

    private final SpaceMarineRepository repository;

    public SpaceMarineService(SpaceMarineRepository repository) {
        this.repository = repository;
    }

    public List<SpaceMarine> listMarines() {
        return repository.findAll();
    }

    public SpaceMarine recruit(SpaceMarine marine) {
        return repository.save(marine);
    }
    
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
