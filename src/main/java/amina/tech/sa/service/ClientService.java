package amina.tech.sa.service;

import amina.tech.sa.entities.Client;
import amina.tech.sa.repository.ClientRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ClientService {
    @Autowired
    ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public void creer(Client client) {
        Client clientDansLaBDD= this.clientRepository.findByEmail(client.getEmail());
        if(clientDansLaBDD==null){
            clientRepository.save(client);
        }



        }
    public List<Client> rechercher(){
        return this.clientRepository.findAll();

    }

    public Client lire(int id) {
        Optional<Client> optionalClient = this.clientRepository.findById(id);
        if(optionalClient.isPresent()){
            return optionalClient.get();
        }
        return null;
    }
    public Client lireOuCreer(Client clientACreer) {
        Client clienDansLaBDD = this.clientRepository.findByEmail(clientACreer.getEmail());
        if (clienDansLaBDD == null) {
            return this.clientRepository.save(clientACreer);

        }
            return clienDansLaBDD;
        }
    }


