package ediae.practica.demohibernate.controllers;

import ediae.practica.demohibernate.services.ClienteModel;

public class ClienteDTO {
    private Long id;
    private String nombre;
    private String email;

    public ClienteDTO(Long id, String nombre, String email) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public static ClienteDTO fromModel(ClienteModel clienteModel) {
        return new ClienteDTO(
            clienteModel.getId(),
            clienteModel.getNombre(),
            clienteModel.getEmail()
        );
    }

}
