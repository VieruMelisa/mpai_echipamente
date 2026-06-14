package org.example.modelechipamente;

import org.example.modelechipamente.model.Cerere;
import org.example.modelechipamente.model.Client;
import org.example.modelechipamente.model.Echipament;
import org.example.modelechipamente.model.StareCerere;
import org.example.modelechipamente.repository.CerereRepository;
import org.example.modelechipamente.repository.ClientRepository;
import org.example.modelechipamente.repository.EchipamentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Objects;

@Component
public class DataLoader implements CommandLineRunner {
    private final ClientRepository clientRepository;
    private final EchipamentRepository echipamentRepository;
    private final CerereRepository cerereRepository;

    public DataLoader( ClientRepository clientRepository, EchipamentRepository echipamentRepository, CerereRepository cerereRepository) {
        this.clientRepository = clientRepository;
        this.echipamentRepository = echipamentRepository;
        this.cerereRepository = cerereRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(Objects.requireNonNull(getClass().getResourceAsStream("/echipamente.txt"))));
        String linie = reader.readLine();
        while(linie!=null){
            String[] parts = linie.split(",");
            Echipament m = new Echipament();
            m.setNume(parts[0]);
            m.setDescriere(parts[1]);
            m.setDisponibil(Boolean.parseBoolean(parts[2].trim()));
            echipamentRepository.save(m);
            linie= reader.readLine();
        }
        reader.close();

        BufferedReader readerPacienti = new BufferedReader(new InputStreamReader(Objects.requireNonNull(getClass().getResourceAsStream("/clienti.txt"))));
        String liniePacienti=readerPacienti.readLine();
        while(liniePacienti!=null){
            String[] parts = liniePacienti.split(",");
            Client p = new Client();
            p.setName(parts[0]);
            p.setEmail(parts[1]);
            clientRepository.save(p);
            liniePacienti=readerPacienti.readLine();
        }
        readerPacienti.close();

        BufferedReader readerCereri = new BufferedReader(new InputStreamReader(Objects.requireNonNull(getClass().getResourceAsStream("/cereri.txt"))));
        String linieCereri = readerCereri.readLine();
        while(linieCereri!=null){
            if(!linieCereri.trim().isEmpty()){
                String[] parts = linieCereri.split(",");
                if(parts.length>=4){
                    String data = parts[0].trim();
                    Long clientId= Long.valueOf(parts[1].trim());
                    Long echipamentId= Long.valueOf(parts[2].trim());
                    StareCerere stareCerere= StareCerere.valueOf(parts[3].trim().toUpperCase());

                    Cerere cerere = new Cerere();
                    cerere.setData(data);
                    cerere.setStare(stareCerere);

                    echipamentRepository.findById(echipamentId).ifPresent(cerere::setEchipament);
                    clientRepository.findById(clientId).ifPresent(cerere::setClient);
                    cerereRepository.save(cerere);
                }
            }
            linieCereri=readerCereri.readLine();
        }
        readerCereri.close();
    }
}
