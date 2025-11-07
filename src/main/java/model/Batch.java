package model;

public class Batch {
	private int batch_Id;
	private String batch_Name;
	private String status;
	private String batch_desc;
	
	public Batch() {
        this.batch_Id = 0;
        this.batch_Name = "";
        this.batch_desc="";
    }
	
	public Batch(String name,String desc) {
        this.batch_Name = name;
        this.batch_desc=desc;
    }
	
	public int getBatchId() { return batch_Id; }
	public void setBatchId(int batch_Id) { this.batch_Id=batch_Id;}
	
	public String getBatchName() { return this.batch_Name;}
	public void setBatchName(String batch_Name) {this.batch_Name=batch_Name;}
	
	public String getStatus() {return this.status;}
	public void setStatus(String status) {this.status=status;}
	
	public String getDesc() {return batch_desc;}
	public void setDesc(String desc) {this.batch_desc=desc;}
} 