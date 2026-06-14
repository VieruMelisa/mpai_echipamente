package org.example.modelechipamente.service;

import org.example.modelechipamente.model.Cerere;
import org.example.modelechipamente.model.Client;
import org.example.modelechipamente.model.StareCerere;
import org.example.modelechipamente.repository.CerereRepository;
import org.example.modelechipamente.repository.ClientRepository;
import org.example.modelechipamente.repository.EchipamentRepository;
import org.example.modelechipamente.request.CerereRequest;
import org.example.modelechipamente.response.CerereResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CerereService {
    @Autowired
    private CerereRepository cerereRepository;
    @Autowired
    private ClientRepository clientRepository;
    @Autowired
    private EchipamentRepository echipamentRepository;

    public List<CerereResponse> getAll(){
       return cerereRepository.findAll().stream().map(cerere -> new CerereResponse(cerere.getId(),cerere.getData(),cerere.getClient().getName(),cerere.getEchipament().getNume(),cerere.getStare())).toList();
    }

    public List<CerereResponse> getCerereCleint(Long id){
        Client client=clientRepository.findById(id).orElseThrow(()->new RuntimeException());
        return cerereRepository
                .findByClient(client)
                .stream()
                .map(cerere->
                        new CerereResponse(
                                cerere.getId(),
                                cerere.getData(),
                                cerere.getClient().getName(),
                                cerere.getEchipament().getNume(),
                                cerere.getStare()))
                .toList();
    }

     public List<CerereResponse> getCerereByStare(String stare){
        if(stare==null || stare.isEmpty()) return getAll();
         StareCerere stareCerere=StareCerere.valueOf(stare);
       return  cerereRepository.findAllByStare(stareCerere).stream().map(cerere->
                        new CerereResponse(
                                cerere.getId(),
                                cerere.getData(),
                                cerere.getClient().getName(),
                                cerere.getEchipament().getNume(),
                                cerere.getStare()))
                .toList();
     }

     public void changeStare(Long id,String stare){
        Cerere cerere=cerereRepository.findById(id).orElseThrow(()->new RuntimeException("Cererea cu id "+id+"  nu exista"));
        cerere.setStare(StareCerere.valueOf(stare));
        cerereRepository.save(cerere);

     }

     public void anuleaza(Long id){
        Cerere cerere=cerereRepository.findById(id).orElseThrow(()->new RuntimeException("Cererea nu a fost gasita"));
        if(cerere.getStare()==StareCerere.CERUTA){
            cerereRepository.delete(cerere);
        }

     }

     public void creaza(CerereRequest cerereRequest){
        Cerere cerere=new Cerere();
        cerere.setData(cerereRequest.getData());
        cerere.setStare(StareCerere.CERUTA);
        clientRepository.findById(cerereRequest.getClientId()).ifPresent(cerere::setClient);
        echipamentRepository.findById(cerereRequest.getEchipamentId()).ifPresent(cerere::setEchipament);

        cerereRepository.save(cerere);
     }


}
