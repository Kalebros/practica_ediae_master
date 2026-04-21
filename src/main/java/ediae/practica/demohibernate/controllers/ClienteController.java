package ediae.practica.demohibernate.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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

}
