<%@ page import="java.util.*,dao.BatchDao,model.Batch"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Batches</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="p-4">
	<h2>All Batches</h2>
	<table class="table table-bordered table-striped">
	    <thead class="table-dark">
	        <tr>
	            <th>Batch ID</th>
	            <th>Batch Name</th>
	            <th>Description</th>
	            <th>Active</th>
	            <th>Actions</th>
	        </tr>
	    </thead>
	    <tbody>
	    <%
	        List<Batch> batches = (List<Batch>) request.getAttribute("batchList");
	        if (batches != null && !batches.isEmpty()) {
	            for (Batch b : batches) {
	    %>
        <tr>
            <td><%= b.getBatchId() %></td>
            <td><%= b.getBatchName() %></td>
            <td><%= b.getDesc() %></td>
            <td><%= b.getStatus() %></td>
            <td>
                <a href="updateBatch?batchId=<%= b.getBatchId() %>" class="btn btn-warning btn-sm">Update</a>
                <a href="deleteBatch?batchId=<%= b.getBatchId() %>" class="btn btn-danger btn-sm"
                   onclick="return confirm('Are you sure you want to delete this batch?')">Delete</a>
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