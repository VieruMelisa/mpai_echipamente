package org.example.modelechipamente.repository;

import org.example.modelechipamente.model.Echipament;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Repository
public interface EchipamentRepository extends JpaRepository<Echipament,Long> {
}
