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

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.when;

public class ClienteServiceUnitTest {

    @Mock
    ClienteRepository clienteRepository;

    @Spy
    @InjectMocks
    private ClienteService clienteService;

    @Test
    void deveRetornarClienteComSucesso() {
        clienteRepository = Mockito.mock(ClienteRepository.class);

        when(clienteRepository.findById(1L)).thenReturn(Optional.of(new Cliente(1L, "Ricardo", "12345678998", "11 912547896")));

        clienteService = new ClienteService(clienteRepository);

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

        when(clienteRepository.findById(1L)).thenReturn(Optional.empty());

        clienteService = new ClienteService(clienteRepository);

        assertThatThrownBy(() -> clienteService.buscarCliente(1L)).isInstanceOf(UserNotFoundException.class)
                .hasMessage("Cliente não encontrado!");
    }
}
