package application;

public class Symptom implements Comparable<Symptom> {
	
	private String symptom_Description;
    private String date_Recorded;
    
    
    
	public Symptom(String symptom_Description, String date_Recorded) {
		super();
		this.symptom_Description = symptom_Description;
		this.date_Recorded = date_Recorded;
	}



	
	public String getSymptom_Description() {
		return symptom_Description;
	}



	
	public void setSymptom_Description(String symptom_Description) {
		this.symptom_Description = symptom_Description;
	}



	public String getDate_Recorded() {
		return date_Recorded;
	}



	public void setDate_Recorded(String date_Recorded) {
		this.date_Recorded = date_Recorded;
	}



	@Override
	public int compareTo(Symptom obj) {
		// TODO Auto-generated method stub
		  return this.symptom_Description.compareTo(obj.symptom_Description);
	}




	@Override
	public String toString() {
		return "Symptom [symptom_Description=" + symptom_Description + ", date_Recorded=" + date_Recorded + "]";
	}
	

}
