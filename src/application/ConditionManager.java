package application;
//هسا هاد الكلاس فيه ما يتعلق ب ال كودنيشن 

public class ConditionManager {

  private DoublyLinkedList<Condition> allConditionsList;
  private DoublyLinkedList<Patient> allPatientsList;
  
 

  public ConditionManager(DoublyLinkedList<Condition> allConditionsList, DoublyLinkedList<Patient> allPatientsList) {
	super();
	this.allConditionsList = allConditionsList;
	this.allPatientsList = allPatientsList;
}

  //helper method 
  private Condition findCondition(String name) {

      Node<Condition> current = allConditionsList.getDummy().next;

      while (current != allConditionsList.getDummy()) {
          if (current.data.getCondName().equalsIgnoreCase(name)) {
              return current.data;
          }
          current = current.next;
      }

      return null;
  }

//ميثود الادد ل كونديشن 
  public boolean addCondition(String name) {
         if (findCondition(name) != null) { 
             return false;
      }
      Condition cond = new Condition(name);
      allConditionsList.add(cond);
      return true;
  }



  //حذف حالة + تحديث المرضى اللي عندهم هاي الحالة
  public boolean deleteCondition(String name) {

      Node<Condition> current = allConditionsList.getDummy().next;
      while (current != allConditionsList.getDummy()) {
          if (current.data.getCondName().equalsIgnoreCase(name)) {

              allConditionsList.delete(current);//نشيل الحالة من الليست الكبيرة 
              
//نلف على المرضى نشوف اذا حدا عندو هاي الحالة الي حذفناها تتغير عندو ل غير معروف 
              Node<Patient> patient = allPatientsList.getDummy().next;
              while (patient != allPatientsList.getDummy()) {
                  if (patient.data.getCondition().equalsIgnoreCase(name)) {
                	  patient.data.setCondition("Unknown so far");
                  }
                  patient=patient.next;
              }
              return true;
          }
          current = current.next;
      }
      return false;
  }


//ابديت ل الكوندشن 
  public boolean updateConditionName(String firstname, String newName) {

      Condition cond = findCondition(firstname);
        if (cond == null) {
           return false;
      }
//نتاكد اذا النيو نيم مش موجود 
      if (findCondition(newName) != null) {
          return false;
      }
      //اذا مش موجود رح نغير ل النيو نيم 
      cond.setCondName(newName);
      //اي حدا عندو النيم القديم لازم نحثو ل الجديد 
      Node<Patient> patient = allPatientsList.getDummy().next; 
           while (patient!= allPatientsList.getDummy()) {
                   if (patient.data.getCondition().equalsIgnoreCase(firstname)) {
        	             patient.data.setCondition(newName);
          }
                   patient = patient.next;
      }
      return true;
  }

// اضافة علاج ل هاي الحالة 
  public boolean addConditionTreatment(String cName, String tName) {

      Condition c = findCondition(cName);
      if (c == null) {
          return false;
      }

      //نتأكد مش مكرر
      Node<String> curr = c.getCondTreatments_take().getDummy().next;

      while (curr != c.getCondTreatments_take().getDummy()) {

          if (curr.data.equalsIgnoreCase(tName)) {
              return false;
          }

          curr = curr.next;
      }

      c.getCondTreatments_take().add(tName);
      return true;
  }

//دليت تريتمنت من كوندشن معينة 
  public boolean deleteConditionTreatment(String cName, String tName) {

      Condition cond = findCondition(cName);
      if (cond == null) {
          return false;
      }

      Node<String> curr = cond.getCondTreatments_take().getDummy().next;
      while (curr != cond.getCondTreatments_take().getDummy()) {
          if (curr.data.equalsIgnoreCase(tName)) {
        	  cond.getCondTreatments_take().delete(curr);
              return true;
          }
          curr = curr.next;
      }
      return false;
  }

//add دوا ل هاي الحالة 
  public boolean addConditionMed(String cName, String medName) {
	  
      Condition cond = findCondition(cName);
      if (cond == null) {
          return false;
      }
      Node<String> current = cond.getCondMedications_take().getDummy().next;
      while (current != cond.getCondMedications_take().getDummy()) {

          if (current.data.equalsIgnoreCase(medName)) {
              return false;
          }
          current = current.next;
      }
      cond.getCondMedications_take().add(medName);
      return true;
  }


//دلييت دواء من هاي الكونديشن 
  public boolean deleteConditionMed(String cName, String medName) {
           Condition cond = findCondition(cName);
      if (cond== null) {
          return false;
      }
      Node<String>  current = cond.getCondMedications_take().getDummy().next;

      while ( current != cond.getCondMedications_take().getDummy()) {

          if (current.data.equalsIgnoreCase(medName)) {
        	  cond.getCondMedications_take().delete(current);
              return true;
              
          }
          current = current .next;
      }
      return false;
  }


// ميثود المرضى الي عندهم حالة مشتركة  معينة 
  public DoublyLinkedList<Patient> getPatientshavesameCond(String cName) {

      DoublyLinkedList<Patient> common = new DoublyLinkedList<>();
             Node<Patient> curr = allPatientsList.getDummy().next;
                while (curr != allPatientsList.getDummy()) {
                       if (curr.data.getCondition().equalsIgnoreCase(cName)) {
                       	  common.add(curr.data);
                       }
                     curr = curr.next;
                }
        return common;
  }

}
