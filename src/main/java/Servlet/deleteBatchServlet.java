package Servlet;

import dao.BatchDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

/**
 * Servlet implementation class deleteBatchServlet
 */;
@WebServlet("/deleteBatch")
public class deleteBatchServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private BatchDao batchDao = new BatchDao(); 	
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public deleteBatchServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 int batchId = Integer.parseInt(request.getParameter("batchId"));
	        try {
	        batchDao.deleteBatch(batchId);
	        }catch(SQLException e){
	        	e.printStackTrace();
	            response.getWriter().println("Error: " + e.getMessage());
	        }
	        
	        // After deleting, redirect back to view page
	        response.sendRedirect("ViewBatch");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
