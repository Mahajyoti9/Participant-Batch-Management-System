package Servlet;
import model.Batch;
import dao.BatchDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/updateBatch")
public class updateBatchServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	private BatchDao batchDao;
	
	@Override
    public void init() throws ServletException {
		batchDao = new BatchDao(); // Make sure this constructor initializes DB connection
    }
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
		int batchId = Integer.parseInt(request.getParameter("batchId"));
        Batch batch= batchDao.getBatchById(batchId); 
        request.setAttribute("batch", batch);
        request.getRequestDispatcher("updateBatch.jsp").forward(request, response);
		}catch(SQLException e){
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int batchId = Integer.parseInt(request.getParameter("batchId"));
        String batchName = request.getParameter("batchName");
        String batchDesc  = request.getParameter("batchDesc");
        String batchActive = request.getParameter("batchActive");

        try {
        Batch batch = new Batch();
        batch.setBatchId(batchId);
        batch.setBatchName(batchName);
        batch.setDesc(batchDesc);
        batch.setStatus(batchActive);

        batchDao.updateBatch(batch); 
        }catch(SQLException e){
        	e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }

        response.sendRedirect("ViewBatch");
	}

}
