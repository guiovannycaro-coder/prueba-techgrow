package com.prueba.interfaces;

import com.prueba.model.Note;

import java.util.List;

public interface NoteInterface {
    List<Note> devolverListaClient() throws Exception;
    List<Note> devolverClientById(int id) throws Exception;
    Note buscarClienteporDato(Note datos)throws Exception;
    String agregarCliente(Note datos)throws Exception;
    String actualizarCliente(Note datos)throws Exception;
    String eliminarCliente(int datos)throws Exception;
}
