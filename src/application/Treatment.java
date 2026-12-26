package application;

public class Treatment implements Comparable<Treatment> {
	private String treatmentID;
    private String treatmentType;    
    private String startDate;    
    private String endDate;
    
	public Treatment(String treatmentID, String treatmentType, String startDate, String endDate) {
		super();
		this.treatmentID = treatmentID;
		this.treatmentType = treatmentType;
		this.startDate = startDate;
		this.endDate = endDate;
	}

	
	public String getTreatmentID() {
		return treatmentID;
	}

	public void setTreatmentID(String treatmentID) {
		this.treatmentID = treatmentID;
	}

	public String getTreatmentType() {
		return treatmentType;
	}

	public void setTreatmentType(String treatmentType) {
		this.treatmentType = treatmentType;
	}

	public String getStartDate() {
		return startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}


	
	
	@Override
	public int compareTo(Treatment obj) {
		// TODO Auto-generated method stub
		 return this.treatmentType.compareTo(obj.treatmentType);
	}
	
	@Override
	public String toString() {
		return "Treatment [treatmentID=" + treatmentID + ", treatmentType=" + treatmentType + ", startDate=" + startDate
				+ ", endDate=" + endDate + "]";
	}

    
    
    
    
    
    
    
    
    
    
    
    
    

} 
