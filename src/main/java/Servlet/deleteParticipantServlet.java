package Servlet;

import dao.ParticipantDao;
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
@WebServlet("/deleteParticipant")
public class deleteParticipantServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private ParticipantDao participantDao = new ParticipantDao(); 	
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public deleteParticipantServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 int participantId = Integer.parseInt(request.getParameter("participantId"));
	        try {
	        participantDao.deleteParticipant(participantId);
	        }catch(SQLException e){
	        	e.printStackTrace();
	            response.getWriter().println("Error: " + e.getMessage());
	        }
	        
	        // After deleting, redirect back to view page
	        response.sendRedirect("viewParticipant");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
