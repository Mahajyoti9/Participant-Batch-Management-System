package model;

public class participant {
	private int participantId;
    private String name;
    private String email;
    private int batchId;
    private String batchName;
    
    public participant() {
        this.participantId = 0;
        this.name = "";
        this.email="";
        this.batchId =0;
        this.batchName="";
    }
	
    public participant(String name,String email,int batchId) {
        this.name = name;
        this.email=email;
        this.batchId =batchId;
        this.batchName="";
    }
    
	public participant(String name,String email,int batchId,String batchName) {
        this.name = name;
        this.email=email;
        this.batchId =batchId;
        this.batchName=batchName;
    }

    public int getParticipantId() { return participantId; }
    public void setParticipantId(int participantId) { this.participantId = participantId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getBatchId() { return batchId; }
    public void setBatchId(int batchId) { this.batchId = batchId; }
    
    public String getBatchName() { return batchName; }
    public void setBatchName(String batchName) { this.batchName = batchName; }
}
