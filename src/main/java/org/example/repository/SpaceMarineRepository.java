package org.example.repository;

import org.example.model.SpaceMarine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.history.RevisionRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpaceMarineRepository extends JpaRepository<SpaceMarine, Long>, RevisionRepository<SpaceMarine, Long, Integer> {
}
