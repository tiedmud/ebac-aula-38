package br.com.ebac.ebac_modulo_54;

import br.com.ebac.ebac_modulo_54.exception.UserNotFoundException;
import br.com.ebac.ebac_modulo_54.model.Cliente;
import br.com.ebac.ebac_modulo_54.repository.ClienteRepository;
import br.com.ebac.ebac_modulo_54.service.ClienteService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@SpringBootTest
public class ClienteServiceIntegrationTest {

    @Autowired
    ClienteRepository clienteRepository;

    @Test
    void deveRetornarClienteComSucesso() {
        Cliente clienteNovo = new Cliente(null, "Ricardo", "12345678998", "11 912547896");

        ClienteService clienteService = new ClienteService(clienteRepository);

        clienteService.salvarCliente(clienteNovo);

        Cliente cliente = clienteService.buscarCliente(1L);

        assertEquals(1L, cliente.getId());
        assertEquals("Ricardo", cliente.getNome());
        assertEquals("12345678998", cliente.getCpf());
        assertEquals("11 912547896", cliente.getTelefone());

        //doReturn(false).when(clienteService.clienteExiste(any()));
    }

    @Test
    void deveRetornarClienteComException() {
        clienteRepository = Mockito.mock(ClienteRepository.class);

        when(clienteRepository.findById(any())).thenReturn(Optional.empty());

        ClienteService clienteService = new ClienteService(clienteRepository);

        assertThatThrownBy(() -> clienteService.buscarCliente(any())).isInstanceOf(UserNotFoundException.class)
                .hasMessage("Cliente não encontrado!");
    }
}
