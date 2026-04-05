package app;
import java.util.ArrayList;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.List;

public class PageST2A implements Handler {
    public static final String URL = "/page2A.html";

    private String generateLGAOptions() {
        JDBCConnection jdbc = new JDBCConnection();
        ArrayList<String> lgaNames = jdbc.getAllLGANames();
        StringBuilder options = new StringBuilder();
        
        for (String lgaName : lgaNames) {
            options.append(String.format("<option value='%s'>%s</option>", lgaName, lgaName));
        }
        
        return options.toString();
    }

    
        
        
        
        
        // Generate table HTML
       
        
        // Add data rows
        
    @Override
    public void handle(Context context) throws Exception {
        
        // Create a simple HTML webpage in a String
        String html = "<html>";
        
        // Add some Head information
        html = html + "<head>" + 
               "<title>Waste & Recycling By LGA</title>";
        html = html + "<link rel='stylesheet' type='text/css' href='common.css' />";
        html = html + "</head>";
        
        // Add the body
        html = html + "<body>";
        
        // Add the topnav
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
                VARIATION OF RECYCLING AND WASTE LEVELS
            </div>
        """;

        // Add Div for page Content
        html = html + """

            <form action='/page2A.html' method='post'>
            <div class='search-container'>
            <div class='form-group'>
            <label for='lga-select'>Select LGAs:</label>
            <div class='select-container'>
            <input type='text' id='search-lga' placeholder='Search LGAs...' style='width: 100%; padding: 8px; margin-bottom: 10px;'>
                    <select id='lga-select' name='lgas' multiple style='width: 100%; height: 100px;'>
                                """ + generateLGAOptions() + """
                         </select>
                            <button type="button" onclick="addSelectedLGA()" class="add-lga-btn">Add LGA</button>
                        </div>
                        <div id="selected-lgas" class="selected-lgas-container">
                            <div class="placeholder">Selected LGAs will appear here</div>
                        </div>
                    </div>



                    <div class="form-group">
                        <label for="resource-type">Select Waste Resource Type:</label><br>
                        <select id="resource-type" name="resourceType" onchange="highlightSubtypes(this.value)" style="width: 200px; padding: 5px; font-size: 16px;">
                            <option value="">-- Select Type --</option>
                            <option value="recyclable">Recyclable</option>
                            <option value="waste">Waste</option>
                            <option value="organics">Organics</option>
                        </select>
                    </div>

                   
                    <div class='checkbox-group'>
                        <label>Recyclable Sub Types:</label>
                        <div class='checkbox-item'>
                            <input type='checkbox' name='recyclableSubTypes' value='kerbsideRecycling'> 
                            <label for='kerbsideRecycling'>Kerbside Recycling</label>
                        </div>
                        <div class='checkbox-item'>
                            <input type='checkbox' name='recyclableSubTypes' value='cdsRecycling'> 
                            <label for='cdsRecycling'>CDS Recycling</label>
                        </div>
                        <div class='checkbox-item'>
                            <input type='checkbox' name='recyclableSubTypes' value='dropOffRecycling'> 
                            <label for='dropOffRecycling'>Drop off Recycling</label>
                        </div>
                        <div class='checkbox-item'>
                            <input type='checkbox' name='recyclableSubTypes' value='cleanupRecycling'> 
                            <label for='cleanupRecycling'>Cleanup Recycling</label>
                        </div>
                    </div>

                    
                    <div class='checkbox-group'>
                        <label>Waste Sub Types:</label>
                        <div class='checkbox-item'>
                            <input type='checkbox' name='wasteSubTypes' value='kerbsideWasteBin'> 
                            <label for='kerbsideWasteBin'>Kerbside Waste Bin</label>
                        </div>
                        <div class='checkbox-item'>
                            <input type='checkbox' name='wasteSubTypes' value='dropOffWaste'> 
                            <label for='dropOffWaste'>Drop Off</label>
                        </div>
                        <div class='checkbox-item'>
                            <input type='checkbox' name='wasteSubTypes' value='cleanupWaste'> 
                            <label for='cleanupWaste'>Clean Up</label>
                        </div>
                    </div>

                    
                    <div class='checkbox-group'>
                        <label>Organics Sub Types:</label>
                        <div class='checkbox-item'>
                            <input type='checkbox' name='organicsSubTypes' value='kerbsideOrganicsBin'> 
                            <label for='kerbsideOrganicsBin'>Kerbside Organics Bin</label>
                        </div>
                        <div class='checkbox-item'>
                            <input type='checkbox' name='organicsSubTypes' value='kerbsideFOGOOrganics'> 
                            <label for='kerbsideFOGOOrganics'>Kerbside FOGO Organics</label>
                        </div>
                        <div class='checkbox-item'>
                            <input type='checkbox' name='organicsSubTypes' value='dropOffOrganics'> 
                            <label for='dropOffOrganics'>Drop off Organics</label>
                        </div>
                        <div class='checkbox-item'>
                            <input type='checkbox' name='organicsSubTypes' value='cleanupOrganics'> 
                            <label for='cleanupOrganics'>Cleanup Organics</label>
                        </div>
                        <div class='checkbox-item'>
                            <input type='checkbox' name='organicsSubTypes' value='councilGardenOrganics'> 
                            <label for='councilGardenOrganics'>Other Council Garden Organics</label>
                        </div>
                    </div>

                    
                    <div class='sort-group'>
                        <label for='sort-by'>Sort by:</label>
                        <select id='sort-by' name='sort-by' style='margin-left: 10px; padding: 5px;'>
                            <option value="lga">LGA</option>
                            <option value="population">Population</option>
                            <option value="houses surveyed">Houses Surveyed</option>
                            <option value="total collected">Total Collected</option>
                            <option value="total recycled">Total Recycled</option>
                            <option value="% recycled">% Recycled</option>
                            <option value="avg waste per house">Avg Waste Per House</option>
                        </select>

                        <select id='sort-order' name='sort-order' style='margin-left: 10px; padding: 5px;'>
                            <option value="ascending">Ascending</option>
                            <option value="descending">Descending</option>
                        </select>

                        
                        <div class='submit-button'>
                            <input type='submit' value='Submit' style='padding: 10px 20px;'>
                        </div>
                        </div>
                        </div>
                    </form>

        
            <script>
                document.getElementById('search-lga').addEventListener('keyup', function() {
                    var filter = this.value.toUpperCase();
                    var select = document.getElementById('lga-select');
                    var options = select.getElementsByTagName('option');

                    for (var i = 0; i < options.length; i++) {
                        var txtValue = options[i].textContent || options[i].innerText;
                        if (txtValue.toUpperCase().indexOf(filter) > -1) {
                            options[i].style.display = '';
                        } else {
                            options[i].style.display = 'none';
                        }
                    }
                });

                function highlightSubtypes(selectedType) {
                   
                    document.querySelectorAll('input[type="checkbox"]').forEach(cb => {
                        cb.disabled = true;
                        cb.parentElement.style.opacity = '0.5';
                    });
                    
                    
                    let subtypeClass = selectedType + 'SubTypes';
                    document.querySelectorAll(`input[name="${subtypeClass}"]`).forEach(cb => {
                        cb.disabled = false;
                        cb.parentElement.style.opacity = '1';
                    });
                }

                // Initial call to set initial state
                highlightSubtypes(document.getElementById('resource-type').value);
            </script>
        """;


        html = html + """
            </div>
        </form>

        <script>
            function addSelectedLGA() {
                var select = document.getElementById('lga-select');
                var selectedLGA = select.value;
                var selectedName = select.options[select.selectedIndex].text;
                
                if (!selectedLGA) {
                    alert('Please select an LGA');
                    return;
                }
                
                if (document.getElementById('selected' + selectedLGA)) {
                    alert('This LGA is already selected');
                    return;
                }
                
                var selectedList = document.getElementById('selected-lgas');
                if (selectedList.querySelector('.placeholder')) {
                    selectedList.innerHTML = '';
                }
                
                var newSelection = document.createElement('div');
                newSelection.id = 'selected' + selectedLGA;
                newSelection.className = 'selected-lga';
                newSelection.innerHTML = `
                <span>${selectedName}</span>
                <input type="hidden" name="lgas[]" value="${selectedLGA}">
                <button type="button" onclick="removeLGA('${selectedLGA}')" class="remove-lga">x</button>
                `;
                
                selectedList.appendChild(newSelection);
                select.value = '';
            }

            function removeLGA(lgaId) {
                var element = document.getElementById('selected' + lgaId);
                if (element) {
                    element.remove();
                    
                var selectedList = document.getElementById('selected-lgas');
                if (selectedList.children.length === 0) {
                        selectedList.innerHTML = '<div class="placeholder">Selected LGAs will appear here</div>';
                    }
                }
            }
        </script>
    """;

        // Add the table if this is a POST request
        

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