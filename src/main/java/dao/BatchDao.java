package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import util.DBConnection;
import model.Batch;

public class BatchDao {
	public boolean addBatch(Batch Batch) throws SQLException{
		boolean isInserted=false;
		String sql="Insert into batch(batch_name,batch_active,batch_desc) values(?,?,?)";
		try(Connection conn=DBConnection.getConnection();
				PreparedStatement stmt=conn.prepareStatement(sql)){
			stmt.setString(1, Batch.getBatchName());
			stmt.setString(2, "Y");
			stmt.setString(3, Batch.getDesc());
			int rows=stmt.executeUpdate();
			if (rows>0) {
				isInserted=true;
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return isInserted;
	}

	
	public List<Batch> getAllBatches() throws SQLException{
		List<Batch> batches=new ArrayList<>();
		try{
			Connection conn=DBConnection.getConnection();
			String sql="Select * from batch";
			PreparedStatement stmt=conn.prepareStatement(sql);
			ResultSet rs=stmt.executeQuery();
			
			while(rs.next()) {
				Batch Batch = new Batch();
                Batch.setBatchId(rs.getInt("batch_id"));
                Batch.setBatchName(rs.getString("batch_name"));
                Batch.setDesc(rs.getString("batch_desc"));
                Batch.setStatus(rs.getString("batch_active"));
                batches.add(Batch);
			}
		}catch (Exception e) {
	        e.printStackTrace();
	    }
		return batches;
	}
	
	// Update a batch
    public void updateBatch(Batch Batch) throws SQLException {
        String sql = "UPDATE batch SET batch_name = ?, batch_active = ?,batch_desc = ? WHERE batch_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
        	stmt.setString(1, Batch.getBatchName());
			stmt.setString(2, Batch.getStatus());
			stmt.setString(3, Batch.getDesc());
            stmt.setInt(4, Batch.getBatchId());
            stmt.executeUpdate();
        }
    }
    
    public void deleteBatch(int id) throws SQLException{
    	String sql="UPDATE batch SET batch_active = 'N' WHERE batch_id = ?";
    	try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
           }
    }
    
    public Batch getBatchById(int id) throws SQLException {
        Batch Batch = null;
        String sql = "SELECT * FROM batch WHERE batch_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Batch = new Batch();
                    Batch.setBatchId(rs.getInt("batch_id"));
                    Batch.setBatchName(rs.getString("batch_name"));
                    Batch.setStatus(rs.getString("batch_active"));
                    Batch.setDesc(rs.getString("batch_desc"));      
                }
            }
        }
        return Batch;
    }
    
    public List<Batch> getAllActiveBatches() throws SQLException{
		List<Batch> batches=new ArrayList<>();
		try{
			Connection conn=DBConnection.getConnection();
			String sql="Select * from batch where batch_active='Y'";
			PreparedStatement stmt=conn.prepareStatement(sql);
			ResultSet rs=stmt.executeQuery();
			
			while(rs.next()) {
				Batch Batch = new Batch();
                Batch.setBatchId(rs.getInt("batch_id"));
                Batch.setBatchName(rs.getString("batch_name"));
                Batch.setDesc(rs.getString("batch_desc"));
                Batch.setStatus(rs.getString("batch_active"));
                batches.add(Batch);
			}
		}catch (Exception e) {
	        e.printStackTrace();
	    }
		return batches;
	}
}
