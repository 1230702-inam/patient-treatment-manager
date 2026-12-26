package application;

public class Medication implements Comparable<Medication> {
	
	    private String medicationID;
	    private String medicationName;
	    private String medicationDosage;
	    private String medicationFrequency;

	
	
	
		public Medication(String medicationID, String medicationName, String medicationDosage,
				String medicationFrequency) {
			super();
			this.medicationID = medicationID;
			this.medicationName = medicationName;
			this.medicationDosage = medicationDosage;
			this.medicationFrequency = medicationFrequency;
		}



		public String getMedicationID() {
			return medicationID;
		}



		public void setMedicationID(String medicationID) {
			this.medicationID = medicationID;
		}



		public String getMedicationName() {
			return medicationName;
		}



		public void setMedicationName(String medicationName) {
			this.medicationName = medicationName;
		}



		
		public String getMedicationDosage() {
			return medicationDosage;
		}



		
		public void setMedicationDosage(String medicationDosage) {
			this.medicationDosage = medicationDosage;
		}



		public String getMedicationFrequency() {
			return medicationFrequency;
		}



		public void setMedicationFrequency(String medicationFrequency) {
			this.medicationFrequency = medicationFrequency;
		}



	@Override
	   public int compareTo(Medication obj) {
        return this.medicationName.compareTo(obj.medicationName);
    }



	@Override
	public String toString() {
		return "Medication [medicationID=" + medicationID + ", medicationName=" + medicationName + ", medicationDosage="
				+ medicationDosage + ", medicationFrequency=" + medicationFrequency + "]";
	}

}
