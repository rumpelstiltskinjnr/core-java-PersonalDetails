/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package personaldetails;

import java.sql.*;

/**
 *
 * @author Administrator
 */
public class Personsoft {
    
    private Statement statement;
    private Connector dbconnector;
    
    public Personsoft(){
        dbconnector = new Connector();
        dbconnector.databaseConnect();
    }
    public String addPersonalDetails(String name, String age, String gender){
        try {
            statement = dbconnector.dbconn.createStatement();

            String query = "INSERT INTO personal_table" +
            "(NAME ,AGE,GENDER)" +
             "VALUES('" + name+ "','" + age+ "','" + gender + "')";
             int result = statement.executeUpdate( query );
             statement.close();
             return "Personal details are successfully added";
        }catch ( SQLException sqlex ) {
            return "Personal details not added\n"+sqlex.toString();
        }
    }
    
}
