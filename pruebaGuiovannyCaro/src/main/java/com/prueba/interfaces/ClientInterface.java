package com.prueba.interfaces;

import com.prueba.model.Client;

import java.util.List;

public interface ClientInterface {
    List<Client> devolverListaClient() throws Exception;
    List<Client> devolverClientById(int id) throws Exception;
    Client buscarClienteporDato(Client datos)throws Exception;
    String agregarCliente(Client datos)throws Exception;
    String actualizarCliente(Client datos)throws Exception;
    String eliminarCliente(int datos)throws Exception;
}
