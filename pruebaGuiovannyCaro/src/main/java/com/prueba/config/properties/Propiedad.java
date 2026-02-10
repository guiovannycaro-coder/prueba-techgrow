package com.prueba.config.properties;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Propiedad {
    Properties propVersion = new Properties();
    Properties propGlobal = new Properties();

    private static Propiedad p = null;

    private Propiedad(){
        try{
            InputStream in = this.getClass().getResourceAsStream("com/prueba/config/properties/version.propetties");
            propVersion.load(in);
            in.close();

            in = this.getClass().getResourceAsStream("com/prueba/config/properties/param.properties");
            propGlobal.load(in);
            in.close();
           }catch(IOException ioe){
           ioe.printStackTrace();
          }
    }

    public static Propiedad getCurrentInstance(){
        if(p == null){
            p = new Propiedad();
        }
        return p;
    }

    public String getVersion(){
        return propVersion.getProperty("VERSION");
    }

    public String getBDjdbc(){
        return propVersion.getProperty("BD.JDBC");
    }

    public String getUsuario(){
        return propVersion.getProperty("BD.USUARIO");
    }

    public String getContrasena(){
        return propVersion.getProperty("BD.CLAVE");
    }

    public String getPathTmp(){
        return propVersion.getProperty("PATH_TMP");
    }

}
