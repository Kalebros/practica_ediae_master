package ediae.practica.demohibernate.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import ediae.practica.demohibernate.services.ClienteModel;
import ediae.practica.demohibernate.services.ClientesService;

@RestController
@RequestMapping("/api/v1")
public class ClienteController {

    @Autowired
    private ClientesService clientesService;

    @GetMapping("/clientes")
    public List<ClienteDTO> getAllClientes() {
        return clientesService.getAllClientes().stream()
        		.map(ClienteDTO::fromModel)
        		.toList();
    }

    @GetMapping("/clientes/{id}")
    public ClienteDTO getClienteById(@PathVariable Long id) {
        return ClienteDTO.fromModel(clientesService.getClienteById(id));
    }

    @PostMapping("/clientes")
    public ClienteDTO createCliente(@RequestBody ClientePostDTO clientePostDTO) {
        return ClienteDTO.fromModel(clientesService.createCliente(ClienteModel.fromPostDTO(clientePostDTO)));
    }

    @PutMapping("/clientes/{id}")
    public ClienteDTO updateCliente(@PathVariable Long id, @RequestBody ClienteDTO clienteDTO) {
        return ClienteDTO.fromModel(clientesService.updateCliente(id, ClienteModel.fromDTO(clienteDTO)));
    }

    @DeleteMapping("/clientes/{id}")
    public void deleteCliente(@PathVariable Long id) {
        clientesService.deleteCliente(id);
    }

}
