<%@ page import="java.util.*,dao.ParticipantDao,model.participant"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Participants</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="p-4">
	<h2>All Participants</h2>
	<table class="table table-bordered table-striped">
	    <thead class="table-dark">
	        <tr>
	            <th>Participant ID</th>
	            <th>Participant Name</th>
	            <th>Email</th>
	            <th>Batch</th>
	            <th>Actions</th>
	        </tr>
	    </thead>
	    <tbody>
	    <%
	        List<participant> participants = (List<participant>) request.getAttribute("participantList");
	        if (participants != null && !participants.isEmpty()) {
	            for (participant p : participants) {
	    %>
        <tr>
            <td><%= p.getParticipantId() %></td>
            <td><%= p.getName() %></td>
            <td><%= p.getEmail() %></td>
            <td><%= p.getBatchName() %></td>
            <td>
                <a href="updateParticipant?participantId=<%= p.getParticipantId() %>" class="btn btn-warning btn-sm">Update</a>
                <a href="deleteParticipant?participantId=<%= p.getParticipantId() %>" class="btn btn-danger btn-sm"
                   onclick="return confirm('Are you sure you want to delete this prticipant?')">Delete</a>
            </td>
        </tr>
    <%
            }
        } else {
    %>
        <tr>
            <td colspan="4" class="text-center">No batches found</td>
        </tr>
    <%
        }
    %>
    </tbody>
</table>

<a href="addBatch.html" class="btn btn-primary">Add New Batch</a>
<a href="index.html" class="btn btn-secondary">Back to Home</a>
	
</body>
</html>