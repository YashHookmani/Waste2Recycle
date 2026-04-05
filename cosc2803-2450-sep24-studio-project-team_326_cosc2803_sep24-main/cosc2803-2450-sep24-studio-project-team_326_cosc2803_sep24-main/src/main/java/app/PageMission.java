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
public class PageMission implements Handler {
    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/mission.html";
    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";
        JDBCConnection jdbc = new JDBCConnection();
        // Add some Head information
        html = html + "<head>" + 
               "<title>Our Mission</title>";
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
        // Add header content block
        html = html + """
            <div class="banner">
        MISSION STATEMENT
    </div>
        """;
        // Add Div for page Content
        html = html + "<div class='content'>";
        // Add HTML for the page content
        html = html + """
             <div class="container">
        <!-- Purpose Section -->
        <div class="purpose">
            <h3>Our Purpose:</h3>
            <p>
                Our website aims to provide understanding of wastage and recycling, 
                offering access to data and resources. Promoting sustainable practices.
            </p>
        </div>

        <!-- Main Image Placeholder -->
        <div style="display: flex; justify-content: center; align-items: center; height: 300px;">
            <img src="missionpageimg.jpg" alt="Main Image" style="width: 50%; max-height: 110%; background-color: #ddd;">
        </div>
        """;


        html = html + "<!-- Team Section -->";
        html = html + "<div class='team'>";
        html = html + "    <h3>Meet the Team:</h3>";
        html = html + "    <p>Name: " + jdbc.getStudent1Name() + " - " + jdbc.getStudent1ID() + "</p>";
        html = html + "    <p>Name: " + jdbc.getStudent2Name() + " - " + jdbc.getStudent2ID() + "</p>";
        html = html + "</div>";
    html = html + "</div>";

    //html = html + """

    html = html + "<!-- Personas Section -->";
    html = html + "<div class='personas'>";
    html = html + "    <div class='persona-box'>";
    html = html + "        <img src='" + jdbc.getPersona1Image() + "' alt='Persona Image'style='width: 50%; max-height: 70%;' >";
    html = html + "        <h4>Name: " + jdbc.getPersona1Name() + "</h4>";
    html = html + "        <p><b>Attributes:</b> " + jdbc.getPersona1Attributes() + "</p>";
    html = html + "        <p><b>Background:</b> " + jdbc.getPersona1Background() + "</p>";
    html = html + "        <p><b>Needs:</b> " + jdbc.getPersona1Needs() + "</p>";
    html = html + "        <p><b>Goals:</b> " + jdbc.getPersona1Goals() + "</p>";
    html = html + "        <p><b>Skills and Experience:</b> " + jdbc.getPersona1Skills() + "</p>";
    //html = html + "        <img src='" + jdbc.getPersona1Image() + "' alt='Persona Image'style='width: 50%; max-height: 70%;' >";
    html = html + "    </div>";

    html = html + "    <div class='persona-box'>";
    html = html + "        <img src='" + jdbc.getPersona2Image() + "' alt='Persona Image'style='width: 50%; max-height: 70%;'>";
    html = html + "        <h4>Name: " + jdbc.getPersona2Name() + "</h4>";
    html = html + "        <p><b>Attributes:</b> " + jdbc.getPersona2Attributes() + "</p>";
    html = html + "        <p><b>Background:</b> " + jdbc.getPersona2Background() + "</p>";
    html = html + "        <p><b>Needs:</b> " + jdbc.getPersona2Needs() + "</p>";
    html = html + "        <p><b>Goals:</b> " + jdbc.getPersona2Goals() + "</p>";
    html = html + "        <p><b>Skills and Experience:</b> " + jdbc.getPersona2Skills() + "</p>";
    //html = html + "        <img src='" + jdbc.getPersona2Image() + "' alt='Persona Image'style='width: 50%; max-height: 70%;'>";
    html = html + "    </div>";

    html = html + "    <div class='persona-box'>";
    html = html + "        <img src='" + jdbc.getPersona3Image() + "' alt='Persona Image'style='width: 50%; max-height: 70%;''>";
    html = html + "        <h4>Name: " + jdbc.getPersona3Name() + "</h4>";
    html = html + "        <p><b>Attributes:</b> " + jdbc.getPersona3Attributes() + "</p>";
    html = html + "        <p><b>Background:</b> " + jdbc.getPersona3Background() + "</p>";
    html = html + "        <p><b>Needs:</b> " + jdbc.getPersona3Needs() + "</p>";
    html = html + "        <p><b>Goals:</b> " + jdbc.getPersona3Goals() + "</p>";
    html = html + "        <p><b>Skills and Experience:</b> " + jdbc.getPersona3Skills() + "</p>";
    //html = html + "        <img src='" + jdbc.getPersona3Image() + "' alt='Persona Image'style='width: 50%; max-height: 70%;''>";
    html = html + "    </div>";
    html = html + "</div>";

    html = html + """
    <!-- Arrow Section -->
    <div class="arrow"> </div>

    <!-- Difficulty Section -->
    <div class="difficulty">
        <h3>Difficulty using the site?</h3>
        <ul>
            <li>'Home' icon on top has all resources and statistics.</li>
            <li>To know about the Company Mission, click 'Our Mission' on top.</li>
            <li>For Team details, You will find it at the Our Mission Page</li>
            <li>To read Personas, click on 'Our Mission' icon.</li>
            <li>To search statistics by LGA, click 'Waste and Recycling by LGA'</li>
            <li>To search statistics by Regional, click 'Waste and Recycling by Region'</li>
            <li>To compare statistics by LGA, click 'Similar LGAs'</li>
            <li>To compare statitics by years, click 'Changes Over Time'</li>
        </ul>
    </div>

            """;
        /* image link for reference: https://au.pinterest.com/pin/waste-management-process-stages-for-garbage-eco-recycling-outline-diagram--732538695658189219/ */
        // This example uses JDBC to lookup the countries
        // JDBCConnection jdbc = new JDBCConnection();
        // Next we will ask this *class* for the Countries
        // ArrayList<LGA> lgas = jdbc.getAllCountries();
        // Add HTML for the countries list
        // html = html + "<h1>All LGAs (from 2018-2019) period in the Waste Recycling database (using JDBC Connection)</h1>" + "<ul>";
        // Finally we can print out all of the Countries
        // for (LGA lga : lgas) {
           // html = html + "<li>" + lga.getCode()
             //           + " - " + lga.getName() + "</li>";
        //}
        // Finish the List HTML
        //html = html + "</ul>";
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