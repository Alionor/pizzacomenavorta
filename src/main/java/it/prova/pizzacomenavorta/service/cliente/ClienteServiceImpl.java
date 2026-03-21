package it.prova.pizzacomenavorta.service.cliente;

import it.prova.pizzacomenavorta.model.Cliente;
import it.prova.pizzacomenavorta.repository.cliente.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ClienteServiceImpl implements ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Transactional(readOnly = true)
    public List<Cliente> listAllElements() {
        return (List<Cliente>) clienteRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Cliente caricaSingoloElemento(Long id) {
        return clienteRepository.findById(id).orElse(null);
    }

/*    @Transactional(readOnly = true)
    public Cliente caricaSingoloElementoEager(Long id) {
        return clienteRepository.findSingleFilmEager(id);
    }*/

    @Transactional
    public void aggiorna(Cliente clienteInstance) {
        clienteRepository.save(clienteInstance);
    }

    @Transactional
    public void inserisciNuovo(Cliente clienteInstance) {
        clienteRepository.save(clienteInstance);
    }

    @Transactional
    public void disattiva(boolean isAttivo, Long idClienteDaDisabilitare) {
        clienteRepository.disableClient(isAttivo, idClienteDaDisabilitare);
    }

    @Transactional(readOnly = true)
    public List<Cliente> findByExample(Cliente example) {
        return clienteRepository.findByExample(example);
    }


}
