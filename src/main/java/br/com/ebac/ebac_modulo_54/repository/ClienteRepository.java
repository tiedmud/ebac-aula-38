package br.com.ebac.ebac_modulo_54.repository;

import br.com.ebac.ebac_modulo_54.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}
