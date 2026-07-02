package utilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;


public class DatabaseUtility 
{

    public static ResultSet executeQuery(String query)
            
    throws Exception 
    {

        Connection connection = DriverManager.getConnection(
        						ConfigReader.getProperty("db.url"),
        						ConfigReader.getProperty("db.username"),
        						ConfigReader.getProperty("db.password"));

        Statement statement = connection.createStatement();

        return statement.executeQuery(query);

    }

}




/* "Yes. I connected Java with MySQL 
 *  using JDBC and validated backend 
 *  data using SQL queries after API execution." */






