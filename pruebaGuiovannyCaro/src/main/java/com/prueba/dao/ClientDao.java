package com.prueba.dao;

import com.prueba.interfaces.ClientInterface;
import com.prueba.model.Client;
import com.prueba.util.executeQueryDB;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ClientDao implements ClientInterface {
    executeQueryDB query = new executeQueryDB();
    ResultSet resultSelect;
    @Override
    public List<Client> devolverListaClient() throws Exception {
        ArrayList<Client> list = new ArrayList<>();
        int estado;
        try{
            String sql = "select * from Client";
            resultSelect = query.executeSelectDB(sql);
            while(resultSelect.next()){
                Client c = new Client();
                c.setId(resultSelect.getInt("id"));
                c.setName(resultSelect.getString("name"));
                list.add(c);
            }

        }catch(Exception e){

        return Collections.emptyList();
        }
        return list;
    }

    @Override
    public List<Client> devolverClientById(int id) throws Exception {
        ArrayList<Client> list = new ArrayList<>();
        int estado;
        try{
            String sql = "select * from Client where id = " + id;
            resultSelect = query.executeSelectDB(sql);
            while(resultSelect.next()){
                Client c = new Client();
                c.setId(resultSelect.getInt("id"));
                c.setName(resultSelect.getString("name"));
                list.add(c);
            }

        }catch(Exception e){

            return Collections.emptyList();
        }
        return list;
    }

    @Override
    public Client buscarClienteporDato(Client datos) throws Exception {
        return null;
    }

    @Override
    public String agregarCliente(Client datos) throws Exception {
      String validaIngreso = "";
        try{

String sql = "insert into Client(name) values('"+ datos + "')";
            boolean rpt = query.executeUpdateDB(sql);
            if(rpt = true){
                validaIngreso = "{ \"codigo\":\"200\",\"mensaje\":\"El registro se ingreso vorrectamente\"}";
            }
         }catch(Exception e){

            validaIngreso = "{ \"codigo\":\"500\",\"mensaje\":\"Hubo algun tipo de Error el registro no se ingreso correctamente\"}";
        }

        return validaIngreso;
    }

    @Override
    public String actualizarCliente(Client datos) throws Exception {
        String validaIngreso = "";
        try{

            String sql = "update Client set name = '"+ datos + "'" +
                    "where is =  '"+ datos + "'";
            boolean rpt = query.executeUpdateDB(sql);
            if(rpt = true){
                validaIngreso = "{ \"codigo\":\"200\",\"mensaje\":\"El registro se iactualizo vorrectamente\"}";
            }
        }catch(Exception e){

            validaIngreso = "{ \"codigo\":\"500\",\"mensaje\":\"Hubo algun tipo de Error el registro no se actualizar correctamente\"}";
        }

        return validaIngreso;
    }

    @Override
    public String eliminarCliente(int datos) throws Exception {
        String validaIngreso = "";
        try{

            String sql = "delete from  Client where is =  '"+ datos + "'";
            boolean rpt = query.executeUpdateDB(sql);
            if(rpt = true){
                validaIngreso = "{ \"codigo\":\"200\",\"mensaje\":\"El registro se elimino vorrectamente\"}";
            }
        }catch(Exception e){

            validaIngreso = "{ \"codigo\":\"500\",\"mensaje\":\"Hubo algun tipo de Error el registro no se elimino correctamente\"}";
        }

        return validaIngreso;
      }
    }

