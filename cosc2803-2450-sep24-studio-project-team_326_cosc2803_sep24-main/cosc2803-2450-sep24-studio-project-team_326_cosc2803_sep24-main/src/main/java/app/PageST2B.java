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

public class PageST2B implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/page2B.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";
        JDBCConnection jdbc = new JDBCConnection();

        // Add some Head information
        html = html + "<head>" + 
               "<title>Waste By Region</title>";

               html = html + "<script src='https://cdn.jsdelivr.net/npm/chart.js'></script>";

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
        REGIONAL DOMESTIC WASTE MANAGEMENT & RECYCLING STATISTICS
    </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";

        // Add HTML for the page content
        html = html + """
        <form action='/page2B.html' method='post'>"
            <div class="search-container">
        <h3>Search Domestic Waste Management Regionally</h3>

        <div class="filter-group">
            <label for='region'>Regional Group:</label>
            <div class="radio-group">
                <label><input type="radio" name="region" value="SMA"> Sydney Metropolitan Area (SMA)</label>
                <label><input type="radio" name="region" value="ERA"> Extended Regulated Area (ERA)</label>
                <label><input type="radio" name="region" value="RRA"> Regional Regulated Area (RRA)</label>
                <label><input type="radio" name="region" value="Rest of NSW"> Rest of NSW</label>
            </div>
        </div>

        <div class="filter-group">
            <label for='resourceType'>Waste Resource Type:</label>
            <div class="radio-group">
                <label><input type="radio" name="resourcetype" value="Recyclables"> Recyclables</label>
                <label><input type="radio" name="resourcetype" value="Organics"> Organics</label>
                <label><input type="radio" name="resourcetype" value="Waste"> Waste</label>
            </div>
        </div>

        <div class='form-group'>
            <label for='thresholdtextbox'>Threshold (in tonnes):</label>
            <input class="form-control" id='thresholdtextbox' name='thresholdtextbox' placeholder="Enter numbers" required>
        </div>

        <div class="filter-group">
            <label for='statistics'>Waste Statistics:</label>
            <div class="radio-group">
                <label><input type="radio" name="statistics" value="Collected"> Collected</label>
                <label><input type="radio" name="statistics" value="Recycled"> Recycled</label>
                <label><input type="radio" name="statistics" value="Disposed"> Disposed</label>
            </div>
        </div>

        <div class="filter-group">
            <label for='sorting'>Sort By:</label>
            <div class="radio-group">
                <label><input type="radio" name="sorting" value="asc"> Ascending</label>
                <label><input type="radio" name="sorting" value="desc"> Descending</label>
            </div>
        </div>

        <button class="button">Search</button>
        </div>
        </form>
        """;

        html = html + "<!-- Search Results Section -->";
        html = html + "<div class='search-container'>";
        html = html + "    <h3>Search Results</h3>";
        html = html + "    <table class='results-table'>";
        html = html + "        <thead>";
        html = html + "            <tr>";
        html = html + "                <th>Annual Period</th>";
        html = html + "                <th>Total Waste Collected</th>";
        html = html + "                <th>Total Waste Recycled</th>";
        html = html + "                <th>Total Waste Disposed</th>";
        html = html + "                <th>% of Waste Disposed</th>";
        html = html + "            </tr>";
        html = html + "        </thead>";
        html = html + "        <tbody>";

        String thresholdString = context.formParam("thresholdtextbox"); 
        String resourceType = context.formParam("resourcetype");
        String region = context.formParam("region");
        String statistics = context.formParam("statistics");
        String order = context.formParam("sorting");

        //System.out.println(region);
        //System.out.println(resourceType);
        //System.out.println(thresholdString);
        //System.out.println(statistics);
        //System.out.println(order);


            if (region == null || resourceType == null || statistics == null || thresholdString == null || order == null) {
                html += "<h4><i>Please fill all the fields :) </i></h4>";
                html += "<h5><i> Please try again with different threshold value, either the threshold value it too high, too low, or the data doesn't exist for that value ^_^</i></h5>";
            } else {
                int threshold = Integer.parseInt(thresholdString); 
                System.out.println(threshold);
                
                ArrayList<String> annualPeriods = jdbc.getAnnualPeriod2B(region, resourceType, statistics, order, threshold);
                ArrayList<String> totalCollected = jdbc.gettotalCollected2B(region, resourceType, statistics, order, threshold);
                ArrayList<String> totalRecycled = jdbc.gettotalRecycled2B(region, resourceType, statistics, order, threshold);
                ArrayList<String> totalDisposed = jdbc.gettotalDisposed2B(region, resourceType, statistics, order, threshold);
                ArrayList<String> percentageRate = jdbc.getPercentage2B(region, resourceType, statistics, order, threshold);

                System.out.println(annualPeriods);
                System.out.println(totalCollected);
                System.out.println(totalRecycled);
                System.out.println(totalDisposed);
                System.out.println(percentageRate);
            
                // System.out.println(percentageRate.size());
                // System.out.println(annualPeriods.size());
                // Loop through the results without size checking
                for (int i = 0; i < annualPeriods.size(); i++) {
                    html = html + "            <tr>";
                    html = html + "                <td>" + annualPeriods.get(i) + "</td>";
                    html = html + "                <td>" + totalCollected.get(i) + "</td>";
                    html = html + "                <td>" + totalRecycled.get(i) + "</td>";
                    html = html + "                <td>" + totalDisposed.get(i) + "</td>";
                    html = html + "                <td>" + percentageRate.get(i) + "</td>";
                    html = html + "            </tr>";
                }
            
            
        
        html = html + "        </tbody>";
        html = html + "    </table>";

        html = html + "<div class='chart-container'>";
        html = html + "<canvas id='lineChart'></canvas>";
        html = html + "</div>";

        html = html + "<script>";
        html = html + "var labels = " + annualPeriods.toString() + ";";
        html = html + "var percentageRateData = " + percentageRate.toString() + ";";

        html = html + "var ctx = document.getElementById('lineChart').getContext('2d');";
        html = html + "var lineChart = new Chart(ctx, {";
        html = html + "    type: 'line',";
        html = html + "    data: {";
        html = html + "        labels: labels,";
        html = html + "        datasets: [{";
        html = html + "            label: '% of Waste Disposed',";
        html = html + "            data: percentageRateData,";
        html = html + "            borderColor: 'rgba(34, 139, 34, 1)',";
        html = html + "            borderWidth: 2,";
        html = html + "            fill: false";
        html = html + "        }]";
        html = html + "    },";
        html = html + "    options: {";
        html = html + "        responsive: true,";
        html = html + "        scales: {";
        html = html + "            x: {";
        html = html + "                title: {";
        html = html + "                    display: true,";
        html = html + "                    text: 'Annual Period'";
        html = html + "                }";
        html = html + "            },";
        html = html + "            y: {";
        html = html + "                title: {";
        html = html + "                    display: true,";
        html = html + "                    text: '% of Waste Disposed'";
        html = html + "                },";
        html = html + "                beginAtZero: true";
        html = html + "            }";
        html = html + "        }";
        html = html + "    }";
        html = html + "});";
        html = html + "</script>";
            }

        html = html + "</div>";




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

