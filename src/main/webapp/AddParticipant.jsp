<%@page import="model.participant"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Batch" %>

<!-- I have used this form for both add and update -->
<html>
<head>
    <title>Add/Update Participant</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
</head>
<body>
	<%
		model.participant participant=(model.participant) request.getAttribute("participant");
		boolean isUpdate= (participant != null);
	%>
    <div class="container mt-4">
    	<div class="card shadow">
     	<div class="card-header bg-primary text-white">
        	<h2><%= isUpdate ? "Update Participant" : "Add Participant" %></h2>
        </div>
        <div class="card-body">
        <form action=" <%= isUpdate ? "updateParticipant" : "addParticipant" %> " method="post">
        	<% if(isUpdate) { %>
        		<!-- Hidden field to send participantId for update -->
        		<input type="hidden" name="participantId" value="<%= participant.getParticipantId() %>">
        	<% } %>
            <div class="form-group">
                <label for="participantName">Name:</label>
                <input type="text" class="form-control" id="participantName" name="participantName" 
                value="<%= isUpdate ? participant.getName() : "" %>" required>
            </div>
            <div class="form-group">
                <label for="participantEmail">Email:</label>
                <input type="email" class="form-control" id="participantEmail" name="participantEmail" 
                value="<%= isUpdate ? participant.getEmail() : "" %>" required>
            </div>
            <div class="form-group">
                <label for="batchId">Batch:</label>
                <select class="form-control" id="batchId" name="batchId" required>
                    <%
                        List<Batch> batches = (List<Batch>) request.getAttribute("batchList");
                        if (batches != null) {
                            for (Batch batch : batches) {
                            	String selected = (isUpdate && batch.getBatchId() == participant.getBatchId()) ? "selected" : "";
                    %>
                        <option value="<%= batch.getBatchId() %>" <%= selected %>> <%= batch.getBatchName() %></option>
                    <%
                            }
                        }
                    %>
                </select>
            </div>
            <button type="submit" class="btn btn-<%= isUpdate ? "warning" : "primary" %>">
            <%= isUpdate ? "Update Participant" : "Add Participant" %></button>
            <a href="index.html" class="btn btn-secondary">Back to Home</a> 		
        </form>
        </div>
    </div>
    </div>
    <!-- Message area -->
    <div id="message" style="display:none;" class="mt-3"></div>

<script>
    // Function to read URL query params
	const urlParams = new URLSearchParams(window.location.search);
	const success = urlParams.get('success');
	const error = urlParams.get('error');
	
	console.log(success);
	console.log(error);
	  
    if (success) {
        document.getElementById("message").innerHTML = 
            `<div class="alert alert-success">${success}</div>`;
            
        let alertBox = document.getElementById("message");
        alertBox.style.display = "block";

        // Auto-hide after 3 seconds
        setTimeout(() => {
            alertBox.classList.add("fade-out");
        }, 3000);

        // Remove from DOM after fade
        setTimeout(() => {
            alertBox.style.display = "none";
        }, 4000);
        
    } else if (error) {
        document.getElementById("message").innerHTML = 
            `<div class="alert alert-danger">${error}</div>`;
            
        let alertBox = document.getElementById("message");
        alertBox.style.display = "block";

        setTimeout(() => {
            alertBox.classList.add("fade-out");
        }, 3000);
        setTimeout(() => {
            alertBox.style.display = "none";
        }, 4000);
    }
</script>
</body>
</html>


