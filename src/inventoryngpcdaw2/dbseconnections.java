/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package inventoryngpcdaw2;
import java.sql.*;
import java.util.Scanner;
/**
 *
 * @author PC-19
 */
public class dbseconnections {
    Connection conn;
     final String MySql="jdbc:mysql://localhost:3306/systema";
     String dbuser="root",dbpass;
     public void connect() {
         try {
             conn = DriverManager.getConnection(MySql,dbuser,dbpass);
             System.out.println("connected...... yarn!!!");
             
         }
      catch (Exception a){
          System.out.println("connection failed !!!");
          a.printStackTrace();

      }

    }
    public void insert(String username, String password){
    try{
         String query = "insert into "
                 +"tbl_koto(username, password) "
                 +"values(?,?)";
         PreparedStatement ptsd = conn.prepareStatement(query);
             ptsd.setString(1, username);
             ptsd.setString(2, password);
             ptsd.executeUpdate();
             System.out.println("ugghh!! wrong hole");
             
    
    }catch(Exception e){
    e.printStackTrace();
    }
    
    }
}
