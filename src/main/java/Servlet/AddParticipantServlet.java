package Servlet;

import jakarta.servlet.ServletException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.participant;

import java.io.IOException;
import java.sql.SQLException;

import dao.ParticipantDao;
import dao.BatchDao;
import model.Batch; 
import java.util.List;

@WebServlet("/addParticipant")
public class AddParticipantServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private ParticipantDao participantDao;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
	@Override
    public void init() throws ServletException {
		participantDao = new ParticipantDao(); // Make sure this constructor initializes DB connection
    }
    public AddParticipantServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// To get all the batches
		try {
		BatchDao batchDao = new BatchDao();
		List<Batch> batches = batchDao.getAllActiveBatches(); // This method should return List<Batch>
		

		// 2. Set the batch list as a request attribute
		request.setAttribute("batchList", batches);
		request.getRequestDispatcher("AddParticipant.jsp").forward(request, response);
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name = request.getParameter("participantName");
        String email= request.getParameter("participantEmail");
        int batchId= Integer.parseInt(request.getParameter("batchId"));

        participant participant = new participant(name,email,batchId);

        try {
            boolean result=participantDao.addParticipant(participant);
            if (result==true)
            	response.sendRedirect("addParticipant?success=Participant added successfully");
            else
            	response.sendRedirect("addParticipant?error=Something went wrong");
        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
        //request.getRequestDispatcher("AddParticipant.jsp").forward(request, response);
	
	}

}
