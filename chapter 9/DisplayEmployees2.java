// prog 9.3: DisplayEmployees2.java
// A Java program to access a DB

import java.sql.*;
import javax.swing.*;

public class DisplayEmployees2 {

    static final String JDBC_DRIVER = "com.mysql.jdbc.Driver";
    static final String DATABASE_URL = "jdbc:mysql://localhost/human_resources";

    public static void main(String args[]) {

        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet;
        ResultSetMetaData metaData;
        String result = "";

        try {
            Class.forName(JDBC_DRIVER);
            connection = DriverManager.getConnection(DATABASE_URL, "user", "user");
            statement = connection.createStatement();

            resultSet = statement.executeQuery("SELECT * FROM employees");
            metaData = resultSet.getMetaData();
            int numberOfColumns = metaData.getColumnCount();

            for (int i = 1; i <= numberOfColumns; i++) {
                result += metaData.getColumnName(i) + "\t";
            }
            result += "\n----------------------------------------";
            result += "--------------------------------------------\n";

            while (resultSet.next()) {
                for (int i = 1; i <= numberOfColumns; i++) {
                    result += resultSet.getObject(i) + "\t";
                }
                result += "\n";
            }

            JOptionPane.showMessageDialog(null, new JTextArea(result),
                    "Employees", JOptionPane.INFORMATION_MESSAGE);
        } catch (ClassNotFoundException classNotFound) {
            classNotFound.printStackTrace();
            System.exit(1);
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
            System.exit(1);
        } finally {
            try {
                statement.close();
                connection.close();
            } catch (Exception exception) {
                exception.printStackTrace();
                System.exit(1);
            }
        }
    }
} // End of the class

