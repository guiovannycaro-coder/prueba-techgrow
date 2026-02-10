package com.prueba.util;

import java.sql.*;

public class executeQueryDB {

    public ResultSet executeSelectDB(String sql){
        try(Connection connection = ConnectionFactory.connectToBb()){
            Statement st = connection.createStatement();
            ResultSet rs = st.executeQuery(sql);
            return rs;
        }catch(SQLException ex){
            return  null;
        }
        }

        public boolean executeUpdateDB(String sql) throws SQLException{
        boolean repult;
            try(Connection connection = ConnectionFactory.connectToBb()){
                PreparedStatement st = connection.prepareStatement(sql);
                st.executeUpdate();
                repult = true;
            }catch(SQLException ex){
                repult = false;
            }
            return repult;
        }

    }
