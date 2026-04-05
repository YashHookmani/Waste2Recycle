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

public class PageST3B implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/page3B.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";
        JDBCConnection jdbc = new JDBCConnection();

        // Add some Head information
        html = html + "<head>" + 
               "<title>Changes over Time</title>";

        // Add some CSS (external file)
        html = html + "<link rel='stylesheet' type='text/css' href='common.css' />";
        html = html + "<script src='https://cdn.jsdelivr.net/npm/chart.js'></script>";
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

        // Add Div for page Content
        html = html + "<div class='content'>";

        // Add HTML for the page content
       html = html + """
        <form action='/page3B.html' method='post'>"   
        <div class="search-container">
        <h2>Search Yearly Domestic Waste Management</h2>

        <div class="form-group">
            <label for="startperiod">Start Period:</label>
            <select id="startperiod" name="startperiod">
             """;
            ArrayList<String> Years = jdbc.getYears(); 
            for (String year : Years) {
                html = html + "<option value='" + year + "'>" + year + "</option> ";
            }
            html = html + """
            </select>
        </div>

        <div class="form-group">
            <label for="endperiod">End Period:</label>
            <select id="endperiod" name="endperiod">
            """;
            for (String year : Years) {
                html = html + "<option value='" + year + "'>" + year + "</option> ";
            }
            html = html + """
            </select>
        </div>

        <div class="filter-group">
            <label for='region3'>Regional Group:</label>
            <div class="radio-group">
                <label><input type="radio" name="region3" value="SMA"> Sydney Metropolitan Area (SMA)</label>
                <label><input type="radio" name="region3" value="ERA"> Extended Regulated Area (ERA)</label>
                <label><input type="radio" name="region3" value="RRA"> Regional Regulated Area (RRA)</label>
                <label><input type="radio" name="region3" value="Rest of NSW"> Rest of NSW</label>
            </div>
        </div>

        <div class="filter-group">
            <label for='resourceType3'>Waste Resource Type:</label>
            <div class="radio-group">
                <label><input type="radio" name="resourcetype3" value="Recyclables"> Recyclables</label>
                <label><input type="radio" name="resourcetype3" value="Organics"> Organics</label>
                <label><input type="radio" name="resourcetype3" value="Waste"> Waste</label>
            </div>
        </div>

        <div class="filter-group">
            <label for='change'>Change in (for result):</label>
            <div class="radio-group">
                <label><input type="radio" name="change" value="Percentage"> Percentage (%)</label>
                <label><input type="radio" name="change" value="Absolute"> Absolute Value</label>
            </div>
        </div>

        <button type="submit">Search</button>
        </div>
        </form>
       """;

    html = html + "<!-- Results Section -->";
    html = html + "<div class='search-container'>";
    html = html + "    <h2>Results for Total Waste Collected & Recycled</h2>";
    html = html + "    <div class='form-group'>";

    String startperiod3b = context.formParam("startperiod"); 
    String endperiod3b = context.formParam("endperiod");
    String region3b = context.formParam("region3");
    String resourceType3b = context.formParam("resourcetype3");
    String change3b = context.formParam("change");

    //System.out.println(startperiod3b);
    //System.out.println(endperiod3b);
    //System.out.println(region3b);
    //System.out.println(resourceType3b);
    //System.out.println(change3b);

    if (region3b == null || resourceType3b == null || startperiod3b == null || endperiod3b == null || change3b == null) {
        html += "<h4><i>Please fill all the fields :) </i></h4>";
    } else {

        String start = jdbc.getstart3B(startperiod3b);
        String end = jdbc.getend3B(endperiod3b);
        String collected = jdbc.getchangecollected3B(region3b, resourceType3b, startperiod3b, endperiod3b, change3b);
        String recycled = jdbc.getchangerecycled3B(region3b, resourceType3b, startperiod3b, endperiod3b, change3b);

    html = html + "        <label> Start Period:</label>";
    html = html + "        <div class='output-box'>" + start + "</div>";
    html = html + "    </div>";
    
    html = html + "    <div class='form-group'>";
    html = html + "        <label> End Period:</label>";
    html = html + "        <div class='output-box'>" + end + "</div>";
    html = html + "    </div>";

    html = html + "    <div class='form-group'>";
    html = html + "        <label> Change in Total Waste Collected:</label>";
    html = html + "        <div class='output-box'>" + collected + " (% / abs)</div>";
    html = html + "    </div>";

    html = html + "    <div class='form-group'>";
    html = html + "        <label> Change in Total Waste Recycled:</label>";
    html = html + "        <div class='output-box'>" + recycled + " (% / abs)</div>";
    html = html + "    </div>";

    html = html + "<div class='chart-container'>";
    html = html + "    <canvas id='chart'></canvas>";
    html = html + "</div>";
    html = html + "<script>";
    html = html + "    var ctx = document.getElementById('chart').getContext('2d');";
    html = html + "    var chart = new Chart(ctx, {";
    html = html + "        type: 'bar',";
    html = html + "        data: {";
    html = html + "            labels: ['Total Waste Collected', 'Total Waste Recycled'],";
    html = html + "            datasets: [{";
    html = html + "                label: 'Total Waste Changes (" + change3b + ")',";
    html = html + "                data: [" + collected + ", " + recycled + "],";
    html = html + "                backgroundColor: ['rgba(169, 169, 169, 0.2)', 'rgba(34, 139, 34, 0.2)'],";
    html = html + "                borderColor: ['rgba(169, 169, 169, 1)', 'rgba(34, 139, 34, 1)'],";
    html = html + "                borderWidth: 1";
    html = html + "            }]";
    html = html + "        },";
    html = html + "        options: {";
    html = html + "            scales: {";
    html = html + "                y: {";
    html = html + "                    beginAtZero: true";
    html = html + "                }";
    html = html + "            }";
    html = html + "        }";
    html = html + "    });";
    html = html + "</script>";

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
