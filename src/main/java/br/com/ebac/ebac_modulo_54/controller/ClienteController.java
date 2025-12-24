package br.com.ebac.ebac_modulo_54.controller;

import br.com.ebac.ebac_modulo_54.model.Cliente;
import br.com.ebac.ebac_modulo_54.service.ClienteService;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {
    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscarCliente(@PathVariable long id) {
        Cliente cliente = clienteService.buscarCliente(id);

        return ResponseEntity.ok(cliente);
    }
}
