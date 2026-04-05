package app;

import java.util.ArrayList;
import java.util.Collections;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.List;

/**
 * Class for Managing the JDBC Connection to a SQLLite Database.
 * Allows SQL queries to be used with the SQLLite Databse in Java.
 *
 * @author Timothy Wiley, 2023. email: timothy.wiley@rmit.edu.au
 * @author Santha Sumanasekara, 2021. email: santha.sumanasekara@rmit.edu.au
 * @author Halil Ali, 2024. email: halil.ali@rmit.edu.au
 */

public class JDBCConnection {

    // Name of database file (contained in database folder)
    public static final String DATABASE = "jdbc:sqlite:database/LGADatabase.db";

    /**
     * This creates a JDBC Object so we can keep talking to the database
     */
    public JDBCConnection() {
        System.out.println("Created JDBC Connection Object");
    }

    /**
     * Get all of the Countries in the database.
     * @return
     *    Returns an ArrayList of LGA objects
     */
    public ArrayList<LGA> getAllCountries() {
        // Create the ArrayList of LGA objects to return
        ArrayList<LGA> lgas = new ArrayList<LGA>();

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "SELECT * FROM lga";
            
            // Get Result
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                // Lookup the columns we need
                int code     = results.getInt("code");
                String name  = results.getString("name");

                // Create an LGA Object
                LGA lga = new LGA(code, name);

                // Add the LGA object to the array
                lgas.add(lga);
            }

            // Close the statement because we are done with it
            statement.close();
        } catch (SQLException e) {
            // If there is an error, lets just pring the error
            System.err.println(e.getMessage());
        } finally {
            // Safety code to cleanup
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }

        // Finally we return all of the countries
        return lgas;
    }

    // TODO: Add your required methods here

    // PERSONA METHODS //

    public String getPersona1Name() {
        String name = null;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT PersonaName FROM Persona WHERE PersonaID = \"p1\";";
            
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                name = results.getString("PersonaName");

            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return name;
    }

    public String getPersona2Name() {
        String name = null;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT PersonaName FROM Persona WHERE PersonaID = \"p2\";";
            
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                name = results.getString("PersonaName");

            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return name;
    }

    public String getPersona3Name() {
        String name = null;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT PersonaName FROM Persona WHERE PersonaID = \"p3\";";
            
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                name = results.getString("PersonaName");

            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return name;
    }

    public String getPersona1Attributes() {
        String attribute = null;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT Attributes FROM Persona WHERE PersonaID = \"p1\";";
            
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                attribute = results.getString("Attributes");
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return attribute;
    }

    public String getPersona2Attributes() {
        String attribute = null;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT Attributes FROM Persona WHERE PersonaID = \"p2\";";
            
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                attribute = results.getString("Attributes");
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return attribute;
    }

    public String getPersona3Attributes() {
        String attribute = null;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT Attributes FROM Persona WHERE PersonaID = \"p3\";";
            
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                attribute = results.getString("Attributes");
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return attribute;
    }

    public String getPersona1Background() {
        String background = null;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT Background FROM Persona WHERE PersonaID = \"p1\";";
            
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                background = results.getString("Background");
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return background;
    }

    public String getPersona2Background() {
        String background = null;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT Background FROM Persona WHERE PersonaID = \"p2\";";
            
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                background = results.getString("Background");
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return background;
    }

    public String getPersona3Background() {
        String background = null;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT Background FROM Persona WHERE PersonaID = \"p3\";";
            
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                background = results.getString("Background");
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return background;
    }

    public String getPersona1Needs() {
        String needs = null;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT Needs FROM Persona WHERE PersonaID = \"p1\";";
            
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                needs = results.getString("Needs");
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return needs;
    }

    public String getPersona2Needs() {
        String needs = null;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT Needs FROM Persona WHERE PersonaID = \"p2\";";
            
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                needs = results.getString("Needs");
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return needs;
    }

    public String getPersona3Needs() {
        String needs = null;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT Needs FROM Persona WHERE PersonaID = \"p3\";";
            
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                needs = results.getString("Needs");
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return needs;
    }

    public String getPersona1Goals() {
        String goals = null;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT Goals FROM Persona WHERE PersonaID = \"p1\";";
            
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                goals = results.getString("Goals");
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return goals;
    }

    public String getPersona2Goals() {
        String goals = null;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT Goals FROM Persona WHERE PersonaID = \"p2\";";
            
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                goals = results.getString("Goals");
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return goals;
    }

    public String getPersona3Goals() {
        String goals = null;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT Goals FROM Persona WHERE PersonaID = \"p3\";";
            
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                goals = results.getString("Goals");
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return goals;
    }

    public String getPersona1Skills() {
        String skills = null;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT SkillsExperience FROM Persona WHERE PersonaID = \"p1\";";
            
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                skills = results.getString("SkillsExperience");
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return skills;
    }

    public String getPersona2Skills() {
        String skills = null;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT SkillsExperience FROM Persona WHERE PersonaID = \"p2\";";
            
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                skills = results.getString("SkillsExperience");
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return skills;
    }

    public String getPersona3Skills() {
        String skills = null;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT SkillsExperience FROM Persona WHERE PersonaID = \"p3\";";
            
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                skills = results.getString("SkillsExperience");
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return skills;
    }

    public String getPersona1Image() {
        String image = null;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT PersonaImage FROM Persona WHERE PersonaID = \"p1\";";
            
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                image = results.getString("PersonaImage");
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return image;
    }

    public String getPersona2Image() {
        String image = null;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT PersonaImage FROM Persona WHERE PersonaID = \"p2\";";
            
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                image = results.getString("PersonaImage");
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return image;
    }

    public String getPersona3Image() {
        String image = null;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT PersonaImage FROM Persona WHERE PersonaID = \"p3\";";
            
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                image = results.getString("PersonaImage");
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return image;
    }

    // STUDENT METHODS //

    public String getStudent1ID() {
        String id = null;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT StudentID FROM STUDENT WHERE studentName LIKE '%yashal%';";
            
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                id = results.getString("StudentID");
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return id;
    }

    public String getStudent2ID() {
        String id = null;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT StudentID FROM STUDENT WHERE studentName LIKE '%ammar%';";
            
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                id = results.getString("StudentID");
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return id;
    }

    public String getStudent1Name() {
        String name = null;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT StudentName FROM STUDENT WHERE studentName LIKE '%yashal%';";
            
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                name = results.getString("StudentName");
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return name;
    }

    public String getStudent2Name() {
        String name = null;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT StudentName FROM STUDENT WHERE studentName LIKE '%ammar%';";
            
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                name = results.getString("StudentName");
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return name;
    }

    public int countLGA201819() {
        // Create the ArrayList to return - this time of Movie objects
        int countLGA = 0;

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "SELECT COUNT(LGAName) as count\r\n" + //
                                "FROM LGA \r\n" + //
                                "WHERE PeriodID = '2018-19';";
            
            // Get Result
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            // The "results" variable is similar to an array
            // We can iterate through all of the database query results
            while (results.next()) {
                // Create a Movie Object

                // Lookup the columns we want, and set the movie object field
                // BUT, we must be careful of the column type!
                // Add the movie object to the array
                countLGA = results.getInt("count");

            }

            // Close the statement because we are done with it
            statement.close();
        } catch (SQLException e) {
            // If there is an error, lets just pring the error
            System.err.println(e.getMessage());
        } finally {
            // Safety code to cleanup
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }

        // Finally we return all of the movies
        return countLGA;
    }




    /* LEVEL 2 SUBTASK B METHODS */

    /*public ArrayList<String> getAnnualPeriod2B(String region, String threshold) {
        ArrayList<String> Wastedata = new ArrayList<String>();
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);
            String query = "SELECT Years, Tcollected, Trecycled, Tdisposed, RecyclingRate\r\n" + //
                                " FROM raw_regional\r\n" + //
                                " WHERE regional_group = " + region + " AND Tcollected > " + threshold + "\r\n" + //
                                " AND Trecycled > " + threshold + " AND Tdisposed > " + threshold + ";";
    
            ResultSet results = statement.executeQuery(query);

            while (results.next()) {
                String data = new String();

                //String.annualPeriod    = results.getInt("Years");
                //String.totalcollected  = results.getString("tcollected");
                //String.totaldisposed  = results.getInt("tdisposed");
                //String.totalrecycled = results.getString("trecycled");
                //String.recyclingRate = results.getString("RecyclingRate");

                Wastedata.add(data);
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return Wastedata;
    } */


    public int countLGA201920() {
        // Create the ArrayList to return - this time of Movie objects
        int countLGA = 0;

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "SELECT COUNT(LGAName) as count\r\n" + //
                                "FROM LGA \r\n" + //
                                "WHERE PeriodID = '2019-20';";
            
            // Get Result
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            // The "results" variable is similar to an array
            // We can iterate through all of the database query results
            while (results.next()) {
                // Create a Movie Object

                // Lookup the columns we want, and set the movie object field
                // BUT, we must be careful of the column type!
                // Add the movie object to the array
                countLGA = results.getInt("count");

            }

            // Close the statement because we are done with it
            statement.close();
        } catch (SQLException e) {
            // If there is an error, lets just pring the error
            System.err.println(e.getMessage());
        } finally {
            // Safety code to cleanup
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }

        // Finally we return all of the movies
        return countLGA;
    }

    public int countHouses201819() {
        // Create the ArrayList to return - this time of Movie objects
        int countHouse = 0;

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "SELECT SUM(HouseSurveyed) as count\r\n" + //
                                "FROM LGA \r\n" + //
                                "WHERE PeriodID = '2018-19';";
            
            // Get Result
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            // The "results" variable is similar to an array
            // We can iterate through all of the database query results
            while (results.next()) {
                // Create a Movie Object

                // Lookup the columns we want, and set the movie object field
                // BUT, we must be careful of the column type!
                // Add the movie object to the array
                countHouse = results.getInt("count");

            }

            // Close the statement because we are done with it
            statement.close();
        } catch (SQLException e) {
            // If there is an error, lets just pring the error
            System.err.println(e.getMessage());
        } finally {
            // Safety code to cleanup
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }

        // Finally we return all of the movies
        return countHouse;
    }

    public int countHouses201920() {
        // Create the ArrayList to return - this time of Movie objects
        int countHouse = 0;

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "SELECT SUM(HouseSurveyed) as count\r\n" + //
                                "FROM LGA \r\n" + //
                                "WHERE PeriodID = '2019-20';";
            
            // Get Result
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            // The "results" variable is similar to an array
            // We can iterate through all of the database query results
            while (results.next()) {
                // Create a Movie Object

                // Lookup the columns we want, and set the movie object field
                // BUT, we must be careful of the column type!
                // Add the movie object to the array
                countHouse = results.getInt("count");

            }

            // Close the statement because we are done with it
            statement.close();
        } catch (SQLException e) {
            // If there is an error, lets just pring the error
            System.err.println(e.getMessage());
        } finally {
            // Safety code to cleanup
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }

        // Finally we return all of the movies
        return countHouse;
    }

    public ArrayList<String> getAnnualPeriod2B(String region, String resourceType, String statistics, String order,  int threshold) {
        ArrayList<String> annualperiod = new ArrayList<String>();
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);
            String query = "SELECT Years \r\n" + //
                                " FROM rawregional \r\n" + //
                                " WHERE regionalgroup = '" + region + "'\r\n" + //
                                " AND wasteresourcetype = '" + resourceType + "'\r\n" + //
                                " AND " + statistics + " > " + threshold + "\r\n" + //
                                " ORDER BY years " + order + ";";
            //System.out.println(query);

            ResultSet results = statement.executeQuery(query);

            while (results.next()) {
                annualperiod.add(results.getString("years"));
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return annualperiod;
    } 

    public ArrayList<String> gettotalCollected2B(String region, String resourceType, String statistics, String order,  int threshold) {
        ArrayList<String> totalCollected = new ArrayList<String>();
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);
            String query = "SELECT collected \r\n" + //
                                " FROM rawregional \r\n" + //
                                " WHERE regionalgroup = '" + region + "'\r\n" + //
                                " AND wasteresourcetype = '" + resourceType + "'\r\n" + //
                                " AND " + statistics + " > " + threshold + "\r\n" + //
                                " ORDER BY years " + order + ";";
    
            ResultSet results = statement.executeQuery(query);

            while (results.next()) {
                totalCollected.add(results.getString("collected"));
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return totalCollected;
    } 

    public ArrayList<String> gettotalRecycled2B(String region, String resourceType, String statistics, String order,  int threshold) {
        ArrayList<String> totalRecycled = new ArrayList<String>();
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);
            String query = "SELECT recycled \r\n" + //
                                " FROM rawregional \r\n" + //
                                " WHERE regionalgroup = '" + region + "'\r\n" + //
                                " AND wasteresourcetype = '" + resourceType + "'\r\n" + //
                                " AND " + statistics + " > " + threshold + "\r\n" + //
                                " ORDER BY years " + order + ";";
    
            ResultSet results = statement.executeQuery(query);

            while (results.next()) {
                totalRecycled.add(results.getString("recycled"));
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return totalRecycled;
    } 

    public ArrayList<String> gettotalDisposed2B(String region, String resourceType, String statistics, String order,  int threshold) {
        ArrayList<String> totalDisposed = new ArrayList<String>();
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);
            String query = "SELECT disposed \r\n" + //
                                " FROM rawregional \r\n" + //
                                " WHERE regionalgroup = '" + region + "'\r\n" + //
                                " AND wasteresourcetype = '" + resourceType + "'\r\n" + //
                                " AND " + statistics + " > " + threshold + "\r\n" + //
                                " ORDER BY years " + order + ";";
    
            ResultSet results = statement.executeQuery(query);

            while (results.next()) {
                totalDisposed.add(results.getString("disposed"));
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return totalDisposed;
    } 

    public ArrayList<String> getPercentage2B(String region, String resourceType, String statistics, String order,  int threshold) {
        ArrayList<String> percentage = new ArrayList<String>();
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);
            String query = "SELECT\r\n" + //
                                " (i.totaldisposed / (o.AlltotalDisposed)) * 100\r\n" + //
                                " AS Percentage\r\n" + //
                                " FROM (\r\n" + //
                                " SELECT ROUND(SUM(" + statistics + ")) AS totalDisposed, years\r\n" + //
                                " FROM rawregional \r\n" + //
                                " WHERE regionalgroup = '" + region + "'\r\n" + //
                                " AND wasteresourcetype = '" + resourceType + "'\r\n" + //
                                " GROUP BY years\r\n" + //
                                " HAVING totalDisposed > " + threshold + "\r\n" + //
                                " ) AS i\r\n" + //
                                " JOIN (\r\n" + //
                                " SELECT ROUND(SUM(" + statistics + ")) AS AlltotalDisposed, years\r\n" + //
                                " FROM rawregional \r\n" + //
                                " WHERE wasteresourcetype = '" + resourceType + "'\r\n" + //
                                " GROUP BY years\r\n" + //
                                " HAVING AlltotalDisposed > " + threshold + "\r\n" + //
                                " ) AS o\r\n" + //
                                " ON i.years = o.years\r\n" + //
                                " WHERE i.years IN (\r\n" + //
                                " SELECT Years \r\n" + //
                                " FROM rawregional \r\n" + //
                                " WHERE regionalgroup = '" + region + "'\r\n" + //
                                " AND wasteresourcetype = '" + resourceType + "'\r\n" + //
                                " AND disposed > " + threshold + "\r\n" + //
                                " ORDER BY years DESC\r\n" + //
                                " )\r\n" + //
                                " ORDER BY i.years DESC;\r\n" + //
                                "";
            //System.out.println(query);
    
            ResultSet results = statement.executeQuery(query);

            while (results.next()) {
                percentage.add(results.getString("percentage"));
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return percentage;
    } 


    

    public ArrayList<String> getAllLGANames() {
        ArrayList<String> lgaNames = new ArrayList<>();
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT DISTINCT LGAName FROM LGA ORDER BY LGAName";
            ResultSet results = statement.executeQuery(query);

            while (results.next()) {
                lgaNames.add(results.getString("LGAName"));
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }

        return lgaNames;
    }

    public String getstart3B(String startperiod3b) {
        String name = startperiod3b;
        return name;
    }

    public String getend3B(String endperiod3b) {
        String name = endperiod3b;
        return name;
    }

    public String getchangecollected3B(String region3b, String resourceType3b, String startperiod3b, String endperiod3b, String change3b) {
        String collected = null;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "";

            if ("Absolute".equals(change3b)) {

                        query = "SELECT\r\n" + //
                                "ABS((SELECT ROUND(SUM(collected)) FROM rawregional \r\n" + //
                                "WHERE regionalgroup = '" + region3b + "'\r\n" + //
                                "AND wasteresourcetype = '" + resourceType3b + "'\r\n" + //
                                "AND Years = '" + startperiod3b +"')\r\n" + //
                                "-\r\n" + //
                                "(SELECT ROUND(SUM(collected)) FROM rawregional \r\n" + //
                                "WHERE regionalgroup = '" + region3b + "'\r\n" + //
                                "AND wasteresourcetype = '" + resourceType3b + "'\r\n" + //
                                "AND Years = '" + endperiod3b +"')) AS changeCollected;";
            } else {
                        query = "SELECT ABS(ROUND((\r\n" + //
                                        "(SELECT ABS(ROUND(SUM(collected))) FROM rawregional \r\n" + //
                                        "WHERE regionalgroup = '" + region3b + "'\r\n" + //
                                        "AND wasteresourcetype = '" + resourceType3b + "'\r\n" + //
                                        "AND Years = '" + startperiod3b +"')\r\n" + //
                                        "-\r\n" + //
                                        "(SELECT ABS(ROUND(SUM(collected))) FROM rawregional \r\n" + //
                                        "WHERE regionalgroup = '" + region3b + "'\r\n" + //
                                        "AND wasteresourcetype = '" + resourceType3b + "'\r\n" + //
                                        "AND Years = '" + endperiod3b +"') \r\n" + //
                                        ")\r\n" + //
                                        "/\r\n" + //
                                        "(SELECT ABS(ROUND(SUM(collected))) FROM rawregional \r\n" + //
                                        "WHERE regionalgroup = '" + region3b + "'\r\n" + //
                                        "AND wasteresourcetype = '" + resourceType3b + "'\r\n" + //
                                        "AND Years = '" + endperiod3b +"') \r\n" + //
                                        "* 100,2\r\n" + //
                                        ")) AS changeCollected;";
            }

            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                collected = results.getString("changeCollected");
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return collected;
    }

    public String getchangerecycled3B(String region3b, String resourceType3b, String startperiod3b, String endperiod3b, String change3b) {
        String recycled = null;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "";

            if ("Absolute".equals(change3b)) {

                query = "SELECT\r\n" + //
                        "ABS((SELECT ROUND(SUM(recycled)) FROM rawregional \r\n" + //
                        "WHERE regionalgroup = '" + region3b + "'\r\n" + //
                        "AND wasteresourcetype = '" + resourceType3b + "'\r\n" + //
                        "AND Years = '" + startperiod3b +"')\r\n" + //
                        "-\r\n" + //
                        "(SELECT ROUND(SUM(recycled)) FROM rawregional \r\n" + //
                        "WHERE regionalgroup = '" + region3b + "'\r\n" + //
                        "AND wasteresourcetype = '" + resourceType3b + "'\r\n" + //
                        "AND Years = '" + endperiod3b +"')) AS changeRecycled;";
            } else {
                query = "SELECT ABS(ROUND((\r\n" + //
                                "(SELECT ABS(ROUND(SUM(recycled))) FROM rawregional \r\n" + //
                                "WHERE regionalgroup = '" + region3b + "'\r\n" + //
                                "AND wasteresourcetype = '" + resourceType3b + "'\r\n" + //
                                "AND Years = '" + startperiod3b +"')\r\n" + //
                                "-\r\n" + //
                                "(SELECT ABS(ROUND(SUM(recycled))) FROM rawregional \r\n" + //
                                "WHERE regionalgroup = '" + region3b + "'\r\n" + //
                                "AND wasteresourcetype = '" + resourceType3b + "'\r\n" + //
                                "AND Years = '" + endperiod3b +"') \r\n" + //
                                ")\r\n" + //
                                "/\r\n" + //
                                "(SELECT ABS(ROUND(SUM(recycled))) FROM rawregional \r\n" + //
                                "WHERE regionalgroup = '" + region3b + "'\r\n" + //
                                "AND wasteresourcetype = '" + resourceType3b + "'\r\n" + //
                                "AND Years = '" + endperiod3b +"') \r\n" + //
                                "* 100,2\r\n" + //
                                ")) AS changeRecycled;";
            }
            //System.out.println(query);
            
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                recycled = results.getString("changeRecycled");
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return recycled;
    }

    public ArrayList<String> getYears() {
        ArrayList<String> years = new ArrayList<>();
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT DISTINCT periodID FROM Period ORDER BY PeriodID ASC;";
            //System.out.println(query);

            ResultSet results = statement.executeQuery(query);

            while (results.next()) {
                years.add(results.getString("periodID"));
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return years;
    }

    public String getval1() {
        return "100";
    }
    public String getval2() {
        return "50";
    }
    public String getval3() {
        return "30";
    }
    public String getval4() {
        return "20";
    }
    public String getval5() {
        return "85%";
    }
    public String getval6() {
        return "90%";
    }
    public String getval7() {
        return "120";
    }
    public String getval8() {
        return "60";
    }
    public String getval9() {
        return "40";
    }
    public String getval10() {
        return "30";
    }
    public String getval11() {
        return "88%";
    }
    public String getval12() {
        return "85%";
    }
    public String getlga3a(String lga3a) {
        String name = lga3a;
        return name;
    }
    public String getsamplelga() {
        return "Hunters Hill";
    }
 }