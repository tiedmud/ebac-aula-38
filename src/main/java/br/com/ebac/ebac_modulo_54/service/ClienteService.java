package br.com.ebac.ebac_modulo_54.service;

import br.com.ebac.ebac_modulo_54.exception.UserNotFoundException;
import br.com.ebac.ebac_modulo_54.model.Cliente;
import br.com.ebac.ebac_modulo_54.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class ClienteService {
    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente buscarCliente(Long id) {
        Optional<Cliente> cliente = clienteRepository.findById(id)
            .map(c -> new Cliente(
                    c.getId(),
                    c.getNome(),
                    c.getCpf(),
                    c.getTelefone()
            )
        );

        if (!clienteExiste(cliente)) {
            throw new UserNotFoundException("Cliente não encontrado!");
        }

        return cliente.get();
    }

    public Cliente salvarCliente(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public boolean clienteExiste(Optional<Cliente> cliente) {
        return cliente.isPresent();
    }
}
