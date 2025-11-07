package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Batch; 
import util.DBConnection;
import model.participant;

public class ParticipantDao {
	
	public List<participant> getAllParticipants() throws SQLException{
		List<participant> participants=new ArrayList<>();
		try{
			Connection conn=DBConnection.getConnection();
			String sql="Select p.participant_id,p.participant_name,p.email,b.batch_id,b.batch_name"
					+ " from participants p join"
					+ " batch b on p.batch_id=b.batch_id order by p.participant_name";
			PreparedStatement stmt=conn.prepareStatement(sql);
			System.out.println(sql);
			ResultSet rs=stmt.executeQuery();
			
			while(rs.next()) {
				participant Participant = new participant();
				Participant.setParticipantId(rs.getInt("participant_id"));
				Participant.setName(rs.getString("participant_name"));
				Participant.setEmail(rs.getString("email"));
				Participant.setBatchId(rs.getInt("batch_id"));
				Participant.setBatchName(rs.getString("batch_name"));
                participants.add(Participant);
                System.out.println("Data is there");
			}
			System.out.println("Query executed, processing results...");
		}catch (Exception e) {
	        e.printStackTrace();
	    }
		return participants;
	}

	public boolean addParticipant(participant Participant) throws SQLException{
		boolean isInserted=false;
		String sql="Insert into participants(participant_name,email,batch_id) values(?,?,?)";
		try(Connection conn=DBConnection.getConnection();
				PreparedStatement stmt=conn.prepareStatement(sql)){
			stmt.setString(1, Participant.getName());
			stmt.setString(2, Participant.getEmail());
			stmt.setInt(3, Participant.getBatchId());
			int rows=stmt.executeUpdate();
			if (rows>0) {
				isInserted=true;
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return isInserted;
	}
	
	public void deleteParticipant(int id) throws SQLException{
    	String sql="DELETE FROM participants where participant_id=?";
    	try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
           }
    }
	
	public participant getParticipantById(int id) throws SQLException {
		participant Participant = null;
        String sql = "SELECT p.participant_id,p.participant_name,p.email,b.batch_id,b.batch_name"
        		+ " FROM participants p join batch b on p.batch_id=b.batch_id "
        		+ "WHERE participant_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                	Participant = new participant();
                	Participant.setParticipantId(rs.getInt("participant_id"));
    				Participant.setName(rs.getString("participant_name"));
    				Participant.setEmail(rs.getString("email"));
    				Participant.setBatchId(rs.getInt("batch_id"));
    				Participant.setBatchName(rs.getString("batch_name"));                }
            }
        }
        return Participant;
    }
	
	public boolean updateParticipant(participant Participant) throws SQLException{
		boolean isUpdated=false;
		String sql="UPDATE participants SET participant_name=? , email=? ,batch_id=? WHERE participant_id=?";
		try(Connection conn=DBConnection.getConnection();
				PreparedStatement stmt=conn.prepareStatement(sql)){
			stmt.setString(1, Participant.getName());
			stmt.setString(2, Participant.getEmail());
			stmt.setInt(3, Participant.getBatchId());
			stmt.setInt(4, Participant.getParticipantId());
			int rows=stmt.executeUpdate();
			if (rows>0) {
				isUpdated=true;
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return isUpdated;
	}
}
