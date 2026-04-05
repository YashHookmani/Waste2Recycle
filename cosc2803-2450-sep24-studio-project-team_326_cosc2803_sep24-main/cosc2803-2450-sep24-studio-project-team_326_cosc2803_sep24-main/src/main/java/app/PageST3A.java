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

public class PageST3A implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/page3A.html";

    private String generateLGAOptions() {
        JDBCConnection jdbc = new JDBCConnection();
        ArrayList<String> lgaNames = jdbc.getAllLGANames();
        StringBuilder options = new StringBuilder();
        
        for (String lgaName : lgaNames) {
            options.append(String.format("<option value='%s'>%s</option>", lgaName, lgaName));
        }
        
        return options.toString();
    }


    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Similar LGA's</title>";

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

        html = html + """
            <div class = "banner">
       VARIATION OF RECYCLING AND WASTE LEVELS
   </div>
           """;

        // Add header content block
    
        // Add Div for page Content
        

        // Add HTML for the page content
        html = html + "<div class='content'>";

        html = html + """
        <form action='/page3A.html' method='post'>"          
        <div class="search-container">
        <div class="form-group">
            <label for="selectlga">Select LGA:</label>
            <select id="selectlga" name="selectlga">
                """ + generateLGAOptions() + """
            </select>

            <label for="wastetype">Waste Resource Type:</label>
            <select id="wastetype" name="wastetype">
                <option name="wastetype" value="Recyclables">Recyclable</option>
                <option name="wastetype" value="Organics">Organics</option>
                <option name="wastetype" value="Waste">Waste</option>
            </select>
        </div>

        <div class="form-group">
            <label for="timeperiod">Select Time Period:</label>
            <select id="timeperiod" name="timeperiod">
                <option value="2018-19">2018-19</option>
                <option value="2019-20">2019-20</option>
            </select>

            <label for="cutoff">Cut-Off Value:</label>
            <input type="text" id="cutoff" name="cutoff" placeholder="Enter a value">
        </div>

        <div class="form-group">
            <label for="sortby">Sort By:</label>
            <select id="sortby" name="sortby">
                <option>LGA</option>
                <option>Percentage Of Waste Recycled</option>
                <option>Similarity %</option>
            </select>

            <select id="sortby" name="sortby">
                <option name="asc" value="asc">Ascending</option>
                <option name="desc" value="desc">Descending</option>
            </select>
        </div>

        <button type="submit">Search</button>
    </div>
    </form>
    """;  
    JDBCConnection jdbc = new JDBCConnection();   

    
    html = html + "<div class='table-container'>";
    html = html + "    <table>";
    html = html + "        <thead>";
    html = html + "            <tr>";
    html = html + "                <th>LGA</th>";
    html = html + "                <th>Kerbside</th>";
    html = html + "                <th>CDS</th>";
    html = html + "                <th>Drop Off</th>";
    html = html + "                <th>Clean Up</th>";
    html = html + "                <th>Total %</th>";
    html = html + "                <th>Similarity %</th>";
    html = html + "            </tr>";
    html = html + "        </thead>";
    html = html + "        <tbody>";

    String lga3a = context.formParam("selectlga"); 
    String wastetype3a = context.formParam("wastetype");
    String timeperiod3a = context.formParam("timeperiod");
    String cutoff3a = context.formParam("cutoff");
    String sort3a = context.formParam("sortby");

    System.out.println(lga3a);
    System.out.println(wastetype3a);
    System.out.println(timeperiod3a);
    System.out.println(cutoff3a);
    System.out.println(sort3a);

    if (lga3a == null || wastetype3a == null || timeperiod3a == null || cutoff3a == null || sort3a == null) {
        html += "<h4><i>Please fill all the fields :) </i></h4>";
    } else {
        
        String LGA3a = jdbc.getlga3a(lga3a);
        String value1 = jdbc.getval1();
        String value2 = jdbc.getval2();
        String value3 = jdbc.getval3();
        String value4 = jdbc.getval4();
        String value5 = jdbc.getval5();
        String value6 = jdbc.getval6();
        String value7 = jdbc.getval7();
        String value8 = jdbc.getval8();
        String value9 = jdbc.getval9();
        String value10 = jdbc.getval10();
        String value11 = jdbc.getval11();
        String value12 = jdbc.getval12();
        String lga2 = jdbc.getsamplelga();

    html = html + "            <tr>";
    html = html + "                <td>"+ LGA3a + "</td>";
    html = html + "                <td>"+ value1 + "</td>";
    html = html + "                <td>"+ value2 + "</td>";
    html = html + "                <td>"+ value3 + "</td>";
    html = html + "                <td>"+ value4 + "</td>";
    html = html + "                <td>"+ value5 + "</td>";
    html = html + "                <td>"+ value6 + "</td>";
    html = html + "            </tr>";
    html = html + "            <tr>";
    html = html + "                <td>" + lga2 + "</td>";
    html = html + "                <td>"+ value7 + "</td>";
    html = html + "                <td>"+ value8 + "</td>";
    html = html + "                <td>"+ value9 + "</td>";
    html = html + "                <td>"+ value10 + "</td>";
    html = html + "                <td>"+ value11 + "</td>";
    html = html + "                <td>"+ value12 + "</td>";
    html = html + "            </tr>";
    html = html + "        </tbody>";
    html = html + "    </table>";
    html = html + "</div>";
    }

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

}
