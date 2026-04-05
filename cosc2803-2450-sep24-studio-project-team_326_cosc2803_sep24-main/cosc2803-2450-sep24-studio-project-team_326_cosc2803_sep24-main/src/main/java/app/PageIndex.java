package app;
import java.util.ArrayList;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
/**
 * Example Index HTML class using Javalin
 * <p>
 * Generate a static HTML page using Javalin
 * by writing the raw HTML into a Java String object
 *
 * @author Timothy Wiley, 2023. email: timothy.wiley@rmit.edu.au
 * @author Santha Sumanasekara, 2021. email: santha.sumanasekara@rmit.edu.au
 * @author Halil Ali, 2024. email: halil.ali@rmit.edu.au
 */
public class PageIndex implements Handler {
    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/";
    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";
        JDBCConnection jdbc = new JDBCConnection();

        // Add some Header information
        html = html + "<head>" + 
               "<title>Home</title>";
        // Add some CSS (external file)
        html = html + "<link rel='stylesheet' type='text/css' href='common.css' />";
        html = html + "</head>";
        // Add the body
        html = html + "<body>";
        // Add the topnav
        // This uses a Java v15+ Text Block
        html = html + """
           <header>
        <img src="logo-placeholder.png" alt="Logo">
        <nav>
            <a href="/">Home</a>
            <a href="mission.html">Our Mission</a>
            <a href="page2A.html">Waste & Recycling By LGA</a>
            <a href="page2B.html">Waste & Recycling By Region</a>
            <a href="page3A.html">Similar LGAs</a>
            <a href="page3B.html">Changes Over Time</a>
        </nav>
    </header>
        """;
        // link where logo-placeholder.png is taken from https://www.flaticon.com/free-icon/recycle-bin_2628705

        // Add header content block
        html = html + """
            <div class="banner">
        VARIATION OF RECYCLING AND WASTE LEVELS
    </div>
        """;
        // Add Div for page Content
        html = html + "<div class=\"main-content\">\r\n" + //
                        "<img src=\"australia-waste-management.jpg\" alt=\"Eye Catching\" class=\"eye-catching-image\">\r\n" + //
                        "</div>";
        // link where australia-waste-management.jpg is taken from: https://crosswrap.com/waste-management-in-australia/  

        // Add HTML for the page content
        html = html + """
            <table class="topics-table">
        <tr>
           
            <th>Total LGAs 2018-19</th>
            <th>Houses surveyed 2018-19</th>
            <th>Total LGAs 2019-20</th>
            <th>Houses surveyed 2019-20</th>
        </tr>
        <tr>
            
            <td><img src="LGA.png" alt=></td>
            <td><img src="House.png" alt=></td>
            <td><img src="LGA.png" alt=></td>
            <td><img src="House.png" alt=></td>
        </tr>
        <tr>
""";

html = html + "         <td>" + jdbc.countLGA201819() + "</td> ";
html = html + "         <td>" + jdbc.countHouses201819()        + "</td> ";
html = html + "         <td>" +    jdbc.countLGA201920()    +  " </td> ";
html = html + "         <td>" +  jdbc.countHouses201920()  + "</td> ";
  html = html + "      </tr> ";
   html = html + " </table>   ";

  html = html + """
        <table class="custom-table">
        <tr>
        <th>Topics Covered In This Website</th>
        </tr>
        <tr>
            <td contenteditable="true">
            <div style="text-align: center; margin-top: 30px; line-height: 1.8;">
        <p>Waste & Recycling Data across NSW</p>
        <p>How this data has altered over time</p>
        <p>The Purpose of this website and our mission</p>
      </div>
            </td>
        </tr>
    </table>


      """;

   
    


     
           
        // Link where LGA.png is from is https://nl.pngtree.com/freepng/cartoon-white-house_7190693.html

        // Link where House.png is from https://www.flaticon.com/free-icon/house_6831963

        // Get the ArrayList of Strings of all countries
        //ArrayList<String> lgas = getAllLGAs();
        // Add HTML for the country list
        //html = html + "<h1>All LGAs (from 2018-2019) period in the Waste Recycling database</h1>" + "<ul>";
        // Finally we can print out all of the countries
        //for (String name : lgas) {
          //  html = html + "<li>" + name + "</li>";
       // }
        // Finish the List HTML
       // html = html + "</ul>";
        // Close Content div
        html = html + "</div>";
        // Footer
        html = html + """
            <div class='footer'>
                <p>Waste Management & Recycling In NSW</p>
            </div>
        """;
        // Finish the HTML webpage
        html = html + "</body>" + "</html>";
        // DO NOT MODIFY THIS
        // Makes Javalin render the webpage
        context.html(html);
    }
    /**
     * Get the names of the countries in the database.
     */
    //public ArrayList<String> getAllLGAs() {
        // Create the ArrayList of String objects to return
      //  ArrayList<String> lgas = new ArrayList<String>();
        // Setup the variable for the JDBC connection
        //Connection connection = null;
        //try {
            // Connect to JDBC data base
          //  connection = DriverManager.getConnection(JDBCConnection.DATABASE);
            // Prepare a new SQL Query & Set a timeout
            //Statement statement = connection.createStatement();
            //statement.setQueryTimeout(30);
            // The Query
            //String query = "SELECT * FROM lga";
            
            // Get Result
            //ResultSet results = statement.executeQuery(query);
            // Process all of the results
            //while (results.next()) {
              //  String lgaName  = results.getString("name");
                // Add the country object to the array
                //lgas.add(lgaName);
           // }
            // Close the statement because we are done with it
            //statement.close();
        //} catch (SQLException e) {
            // If there is an error, lets just print the error
          //  System.err.println(e.getMessage());
            //e.printStackTrace();
        //} finally {
            // Safety code to cleanup
          //  try {
            //    if (connection != null) {
              //      connection.close();
                //}
            //} catch (SQLException e) {
                // connection close failed.
              //  System.err.println(e.getMessage());
                //e.printStackTrace();
           // }
        //}
        // Finally we return all of the countries
      //  return lgas;
    }
