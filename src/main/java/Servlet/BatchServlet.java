package Servlet;

import jakarta.servlet.ServletException;
import java.sql.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import dao.BatchDao;
import model.Batch;

/**
 * Servlet implementation class Batch
 */
@WebServlet("/addBatch")
public class BatchServlet extends HttpServlet {
	private BatchDao batchDao;
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
	@Override
    public void init() throws ServletException {
		batchDao = new BatchDao(); // Make sure this constructor initializes DB connection
    }
	
    public BatchServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		// TODO Auto-generated method stub
		//int id =Integer.parseInt(request.getParameter("batchId"));
        String name = request.getParameter("batchName");
        String desc= request.getParameter("batchDesc");

        Batch batch = new Batch(name,desc);

        try {
            boolean result=batchDao.addBatch(batch);
            if (result==true)
            	response.sendRedirect("addBatch.html?success=Batch added successfully");
            else
            	response.sendRedirect("addBatch.html?error=Something went wrong");
           // response.sendRedirect("batch-success.html"); // optional success page
            //response.getWriter().println("New Batch is created successfully");
        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
		doGet(request, response);
	}

}
