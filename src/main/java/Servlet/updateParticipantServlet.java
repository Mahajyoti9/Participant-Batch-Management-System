package Servlet;
import model.Batch;
import model.participant;
import dao.BatchDao;
import dao.ParticipantDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import jakarta.servlet.RequestDispatcher;

@WebServlet("/updateParticipant")
public class updateParticipantServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	private ParticipantDao participantDao;
	
	@Override
    public void init() throws ServletException {
		participantDao = new ParticipantDao(); // Make sure this constructor initializes DB connection
    }
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			BatchDao batchDao = new BatchDao();
			List<Batch> batches = batchDao.getAllActiveBatches(); // This method should return List<Batch>
			request.setAttribute("batchList", batches);
			
			int participantId = Integer.parseInt(request.getParameter("participantId"));
	        participant participant= participantDao.getParticipantById(participantId); 
	        request.setAttribute("participant", participant);
	        
	        request.getRequestDispatcher("AddParticipant.jsp").forward(request, response);
			}catch(SQLException e){
	            e.printStackTrace();
	            response.getWriter().println("Error: " + e.getMessage());
	        }
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {  
        	
			int participantId = Integer.parseInt(request.getParameter("participantId"));  // hidden input field in form
	        String name = request.getParameter("participantName");
	        String email = request.getParameter("participantEmail");
	        int batchId = Integer.parseInt(request.getParameter("batchId"));
	        
	        participant participant = new participant(name, email, batchId);
	        participant.setParticipantId(participantId);

        
        	boolean result = participantDao.updateParticipant(participant);
        	/*List<participant> participants = participantDao.getAllParticipants();
            request.setAttribute("participants", participants);
            
            if (result) {
                request.setAttribute("success", "Participant updated successfully!");
            } else {
                request.setAttribute("error", "Update failed. Please try again.");
            }
            
            RequestDispatcher rd = request.getRequestDispatcher("ViewParticipants.jsp");
            rd.forward(request, response);*/
        	
        	response.sendRedirect("viewParticipant");
            
        }catch(SQLException e){
        	e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }

	}

}
