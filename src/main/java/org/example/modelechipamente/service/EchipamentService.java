package org.example.modelechipamente.service;

import org.example.modelechipamente.repository.EchipamentRepository;
import org.example.modelechipamente.response.EchipamentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EchipamentService {
    @Autowired
    private EchipamentRepository echipamentRepository;
    public List<EchipamentResponse> getAll(){
        return echipamentRepository.findAll().stream().map(echipament -> new EchipamentResponse(echipament.getId(),echipament.getNume(),echipament.getDescriere(),echipament.isDisponibil())).toList();
    }

}
