package com.prueba.util;

import com.prueba.config.properties.Propiedad;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
    public static Connection connectToBb() throws SQLException{

        String cnnString = Propiedad.getCurrentInstance().getBDjdbc();
        String username = Propiedad.getCurrentInstance().getUsuario();
        String password = Propiedad.getCurrentInstance().getContrasena();

        return DriverManager.getConnection(cnnString,username,password);
    }
}
