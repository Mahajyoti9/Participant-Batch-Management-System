<%@ page import="model.Batch" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
<meta charset="UTF-8">
<title>Update Batch</title>
<!-- Bootstrap CSS -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
	<h2>Update Batch</h2>
	<%
        Batch batch = (Batch) request.getAttribute("batch");
    %>
	<form action="updateBatch" method="post">
	
		<input type="hidden" name="batchId" value="<%= batch.getBatchId() %>"/>
				
		<div class="mb-3">
			<label class="form-control" class="form-label">Batch Name:</label>
			<input type="text" name="batchName" class="form-control" value="<%= batch.getBatchName() %>" required>
		</div>
		
		<div class="mb-3">
			<label class="form-control" class="form-label">Description:</label>
			<input type="text" name="batchDesc" class="form-control" value="<%= batch.getDesc() %>" required>
		</div>
		
		<input type="hidden" name="batchActive" value="<%= batch.getStatus() %>"/>
			
		<button type="submit" class="btn btn-success">Update Batch</button>
		<a href="ViewBatch" class="btn btn-secondary">Cancel</a>  
		</form>
</body>
</html>