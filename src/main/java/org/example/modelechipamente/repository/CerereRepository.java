package org.example.modelechipamente.repository;

import org.example.modelechipamente.model.Cerere;
import org.example.modelechipamente.model.Client;
import org.example.modelechipamente.model.StareCerere;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;

@Repository
public interface CerereRepository extends JpaRepository<Cerere,Long> {
    List<Cerere> findByClient(Client client);
    List<Cerere> findAllByStare(StareCerere stare);
}
