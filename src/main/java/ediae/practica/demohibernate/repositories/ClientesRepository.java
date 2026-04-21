package ediae.practica.demohibernate.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import ediae.practica.demohibernate.entities.ClienteEntity;

public interface ClientesRepository extends JpaRepository<ClienteEntity, Long> {

}
