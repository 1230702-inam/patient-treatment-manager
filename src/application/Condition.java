package application;

public class Condition implements Comparable<Condition>{
	
	 private String condName;
	//تو لينكد ليست وحدة عشان العلاجات المطلوبة والتانية عشان الادوية لهاي الحالة 
	private DoublyLinkedList<String> CondTreatments_take;
	
	 private DoublyLinkedList<String> CondMedications_take;
	 
	
	
	
	
	public Condition(String condName) {
			
		super();
		CondTreatments_take =  new DoublyLinkedList<>();
		CondMedications_take =  new DoublyLinkedList<>();
		this.condName = condName;
	}

	


	public DoublyLinkedList<String> getCondTreatments_take() {
		return CondTreatments_take;
	}


	public void setCondTreatments_take(DoublyLinkedList<String> condTreatments_take) {
		CondTreatments_take = condTreatments_take;
	}



	public DoublyLinkedList<String> getCondMedications_take() {
		return CondMedications_take;
	}




	public void setCondMedications_take(DoublyLinkedList<String> condMedications_take) {
		CondMedications_take = condMedications_take;
	}




	
	public String getCondName() {
		return condName;
	}




	public void setCondName(String condName) {
		this.condName = condName;
	}




	@Override
	public int compareTo(Condition obj) {
		// TODO Auto-generated method stub
		return this.condName.compareTo(obj.condName);
  
	}



	@Override
	public String toString() {
		return "Condition [CondTreatments_take=" + CondTreatments_take + ", CondMedications_take="
				+ CondMedications_take + ", condName=" + condName + "]";
	}
    
}
