package application;

public class Patient implements Comparable<Patient>{

	private int patientID;
    private String name;
    private int age;
    private String condition;
    
    //هسا هون مطلوب منا نعمل 3 ليست عشان كل بيشنت 
    //رح يكون عندو 3 شغلات وهي الادوية والعلاج والاعراض 
    private DoublyLinkedList<Treatment> TreatmentsDList;
    private DoublyLinkedList<Medication> MedicationsDList;
    private DoublyLinkedList<Symptom> SymptomsDList;
    
    public Patient(int patientID, String name, int age, String condition) {
		super();
		this.patientID = patientID;
		this.name = name;
		this.age = age;
		this.condition = condition;
		
		
		TreatmentsDList= new DoublyLinkedList<>();
		MedicationsDList= new DoublyLinkedList<>();
		SymptomsDList= new DoublyLinkedList<>();
	}

    public int getPatientID() {
		return patientID;
	}

	public void setPatientID(int patientID) {
		this.patientID = patientID;
	}


	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}



	public int getAge() {
		return age;
	}



	/**
	 * @return the teatmentsDList
	 */
	public DoublyLinkedList<Treatment> getTreatmentsDList() {
		return TreatmentsDList;
	}

	/**
	 * @param teatmentsDList the teatmentsDList to set
	 */
	public void setTreatmentsDList(DoublyLinkedList<Treatment> teatmentsDList) {
		TreatmentsDList = teatmentsDList;
	}

	
	public DoublyLinkedList<Medication> getMedicationsDList() {
		return MedicationsDList;
	}

	/**
	 * @param medicationsDList the medicationsDList to set
	 */
	public void setMedicationsDList(DoublyLinkedList<Medication> medicationsDList) {
		MedicationsDList = medicationsDList;
	}

	/**
	 * @return the symptomsDList
	 */
	public DoublyLinkedList<Symptom> getSymptomsDList() {
		return SymptomsDList;
	}

	/**
	 * @param symptomsDList the symptomsDList to set
	 */
	public void setSymptomsDList(DoublyLinkedList<Symptom> symptomsDList) {
		SymptomsDList = symptomsDList;
	}

	public void setAge(int age) {
		this.age = age;
	}


	public String getCondition() {
		return condition;
	}


	public void setCondition(String condition) {
		this.condition = condition;
	}

	@Override
	public String toString() {
		return "Patient [patientID=" + patientID + ", name=" + name + ", age=" + age + ", condition=" + condition + "]";
	}

	@Override
	public int compareTo(Patient obj) {
		// TODO Auto-generated method stub
		 return this.name.compareTo(obj.name);
	}

	
}
