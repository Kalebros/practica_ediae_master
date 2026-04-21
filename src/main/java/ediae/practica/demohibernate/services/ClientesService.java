package ediae.practica.demohibernate.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ediae.practica.demohibernate.entities.ClienteEntity;
import ediae.practica.demohibernate.repositories.ClientesRepository;

@Service
public class ClientesService {

    @Autowired
    private ClientesRepository clientesRepository;

    public List<ClienteModel> getAllClientes() {
        // Lógica para obtener todos los clientes
    	return clientesRepository.findAll().stream()
    			.map(ClienteModel::fromEntity)
    			.toList();
    }

    public ClienteModel getClienteById(Long id) {
        // Lógica para obtener un cliente por su ID
        return clientesRepository.findById(id)
        		.map(ClienteModel::fromEntity)
        		.orElse(null);
    }

    public ClienteModel createCliente(ClienteModel cliente) {
        // Lógica para crear un nuevo client
        ClienteEntity clienteEntity = new ClienteEntity();
        clienteEntity.setNombre(cliente.getNombre());
        clienteEntity.setEmail(cliente.getEmail());
        return ClienteModel.fromEntity(clientesRepository.save(clienteEntity));
    }

    public ClienteModel updateCliente(Long id, ClienteModel cliente) {
        // Lógica para actualizar un cliente existente
        Optional<ClienteEntity> optionalCliente = clientesRepository.findById(id);
        if (optionalCliente.isPresent()) {
            ClienteEntity clienteEntity = optionalCliente.get();
            clienteEntity.setNombre(cliente.getNombre());
            clienteEntity.setEmail(cliente.getEmail());
            return ClienteModel.fromEntity(clientesRepository.save(clienteEntity));
        } else {
            return null;
        }
    }

    public void deleteCliente(Long id) {
        // Lógica para eliminar un cliente por su ID
        clientesRepository.deleteById(id);
    }

}
