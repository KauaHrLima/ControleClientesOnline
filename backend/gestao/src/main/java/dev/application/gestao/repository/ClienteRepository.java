package dev.application.gestao.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.application.gestao.model.Clientes;

public interface ClienteRepository extends JpaRepository<Clientes, Integer> {
    Optional<Clientes> findByEmailCliente(String emailCliente);

    Optional<Clientes> findByCpfCliente(String cpfCliente);

    Optional<Clientes> findByRgCliente(String rgCliente);

    boolean existsByEmailCliente(String emailCliente);

    boolean existsByCpfCliente(String cpfCliente);

    boolean existsByRgCliente(String rgCliente);
}