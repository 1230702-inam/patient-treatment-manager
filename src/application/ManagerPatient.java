package application;

public class ManagerPatient {

    //الليستات الرئيسية يلي رح نشتغل عليهم
    private DoublyLinkedList<Patient> allPatientsList;
    private DoublyLinkedList<Condition> allConditionsList;
    private DoublyLinkedList<Treatment> allTreatmentsList;
    private DoublyLinkedList<Medication> allMedicationsList;

    //اوبجكت من كلاس قراءة الملفات
    private ReedFromAllFile ReadFilesHelper;


    //الكونستركتر بستقبل الليستات من برا وبخزنها هون
    public ManagerPatient(DoublyLinkedList<Patient> allPatientsList,  DoublyLinkedList<Condition> allConditionsList,
    		                              DoublyLinkedList<Treatment> allTreatmentsList,  DoublyLinkedList<Medication> allMedicationsList) {

        this.allPatientsList = allPatientsList;
        this.allConditionsList = allConditionsList;
        this.allTreatmentsList = allTreatmentsList;
        this.allMedicationsList = allMedicationsList;

        //هسا بنعمل اوبجكت ريدر ونمرر كل الليستات
        ReadFilesHelper = new ReedFromAllFile(this.allPatientsList, this.allConditionsList, this.allTreatmentsList, this.allMedicationsList);
                                    

                                    
    }
    //helper function 
    //عشان  نتاكد اذا الكونديشن موجود او لا وبستعملها بالميثود تبع الادد 
    private Condition findCondition(String conditionName) {

        Node<Condition> check = allConditionsList.getDummy().next;

        while (check != allConditionsList.getDummy()) {
            if (check.data.getCondName().equalsIgnoreCase(conditionName)) {
                return check.data; 
            }
            check = check.next;
        }

        return null; 
    }
    
    //ميثود ادد بيشنت على الليست 
    public boolean addPatient(int id, String name, int age, String conditionName) {

        //اول شي: نتأكد ما في مريض نفس الـ ID
        Node<Patient> curr = allPatientsList.getDummy().next;
        while (curr != allPatientsList.getDummy()) {

            if (curr.data.getPatientID() == id) {
                return false;
                }
            curr = curr.next;
        }
//تشك  انو الكودشن موجود 
        Condition condition = findCondition(conditionName);
        if (condition == null) {
            return false; 
        }
        Patient p = new Patient(id, name, age, conditionName);
        allPatientsList.add(p);

        return true; 
    }


    //ميثود ال سيرتش باي ايدي 
    public Patient searchPatientByID(int id) {
    	Node<Patient> current = allPatientsList.getDummy().next;
    	while (current != allPatientsList.getDummy()) {
    		 if (current.data.getPatientID() == id) {
    	            return current.data;
    	        }
    		 current = current.next;
    	}
    	 return null;
    
    }
    //search by name سواء الحروف المدلخة صغيرة اة كبيرة 
    public Patient searchPatientByName(String name) {
        Node<Patient> current = allPatientsList.getDummy().next;
               while (current != allPatientsList.getDummy()) {
            	   
                      if (current.data.getName().equalsIgnoreCase(name)) {
                          return current.data;
            }
             current = current.next;
        }
        return null;
    }
    public boolean deletePatient(int id) {
    	//الكرنت عشان يمشي ع كل الليست 
    	 Node<Patient> curr = allPatientsList.getDummy().next;
    	    while (curr != allPatientsList.getDummy()) {
    	    	if (curr.data.getPatientID() == id) {
    	    		  allPatientsList.delete(curr);
    	    		  return true;  
}
    	    	  curr = curr.next;
    	    }
    	    return false;
    }
    
    
  //   ميثود الابديت 
    public boolean updatePatient(int id, String updatName, int updatAge, String updatCond) {
    	
                 Patient Updated = searchPatientByID(id);//البحث عن الايدي الي بدنا نحذفو
                 if (Updated == null) {
                     return false;
                 }
      
               Condition condexist = findCondition(updatCond);
                 if (condexist== null) { 
        	   return false;
           }
                 Updated.setName(updatName);
                 Updated.setAge(updatAge);
                 Updated.setCondition(updatCond);

        return true;
    }
    // ميثود ادد تريتمنت ل بيشنت مع تشك 
    public boolean addTreatmentToPatient(int patientID, Treatment AddnewTreatment) {

                Patient patinet = searchPatientByID(patientID);
                if (patinet == null) {
                	return false;
                }

        //نجيب اسم الحالة تبعتو
        String condName = patinet.getCondition();
        Condition cond = findCondition(condName);  //نلاقي cond obj
        if (cond == null) {
        	return false;
        }
        boolean isalload = false;

        Node<String> curr = cond.getCondTreatments_take().getDummy().next;
        while (curr != cond.getCondTreatments_take().getDummy()) {
        	if (curr.data.equalsIgnoreCase(AddnewTreatment.getTreatmentType())) {
            	isalload = true;
                break;
            }
        	curr = curr.next;
        }
        if (!isalload) {
            return false;
        }
        patinet.getTreatmentsDList().add(AddnewTreatment);
        return true; 
    }

    //ميثود حذف ال تريتمنت باي تريتمنت ايدي 
    public boolean deleteTreatmentFromPatient(int patientID, String treatmentID) {

        Patient patient = searchPatientByID(patientID);
        if (patient == null) {
            return false;
        }
        DoublyLinkedList<Treatment> treetList = patient.getTreatmentsDList();//نجيب ليست ال ترتيمتنت عشان تقدر نحذف المراد منها 
        Node<Treatment> curr = treetList.getDummy().next;
        while (curr != treetList.getDummy()) {
        	if (curr.data.getTreatmentID().equalsIgnoreCase(treatmentID)) {
            	treetList.delete(curr);
                return true; 
            }
        	 curr = curr.next;
        }
        return false; 
    }
    
    // ميثود ادد مدكيشن ل االبيشنت حسب حالتو م
    public boolean addMedicToPatient(int patientID, Medication addnewMedication) {
        //نلاقي المريض
        Patient patient = searchPatientByID(patientID);
           if (patient == null) {
            return false; 
            }
        String conditionName = patient.getCondition();
        //نلاقي condition object
        Condition cond = findCondition(conditionName);
           if (cond == null) {
            return false; 
            }
        boolean isallod = false;

        Node<String> curr = cond.getCondMedications_take().getDummy().next;
        while (curr != cond.getCondMedications_take().getDummy()) {
        	if (curr.data.equalsIgnoreCase(addnewMedication.getMedicationName())) {
            	isallod = true;
                break;
            }
        	 curr = curr.next;
        }
        //ما بنضيفو اذا مش مسموح
        if (!isallod) {
            return false;
        }
        patient .getMedicationsDList().add(addnewMedication);
         return true; 
    }
    
    
    //ميثود تحذف دوا بيشنت باي مدكيشن ايدي 
    public boolean deleteMedicFromPatient(int patientID, String medID) {
             Patient patient = searchPatientByID(patientID);
               if (patient== null) {
                  return false;
               }
        //نجيب ليست الادوية
        DoublyLinkedList<Medication> medilist = patient.getMedicationsDList();
           Node<Medication> curr = medilist.getDummy().next;
           while (curr != medilist.getDummy()) {
        	   if (curr.data.getMedicationID().equalsIgnoreCase(medID)) {
        		   medilist.delete(curr);
                   return true; 
               }
        	   curr = curr.next;
           }
           return false; 
    }
    
    //ميثود ادد نيو سمبشن ل البيشنت 
    public boolean addSympToPatient(int patientID, Symptom addnewSymtion) {
        Patient patent = searchPatientByID(patientID);
        if (patent == null) {
            return false;
            }
        patent.getSymptomsDList().add(addnewSymtion);
        return true;
    }

    //ميثود عشان الديت ل ارعاض مريض 
    public DoublyLinkedList<Symptom> getSymptomsDate(int patientID) {

        Patient patient = searchPatientByID(patientID);
           if (patient== null) {
            return null;
        }
        return patient.getSymptomsDList();
    }
    

    
    //ميثود ريموف حسب دسكربشن عشان ما في ايدي  
    public boolean removSympfromPatient_Disc(int patientID, String sympDescr) {
        Patient patient = searchPatientByID(patientID);
           if (patient== null) {
              return false;
        }
        DoublyLinkedList<Symptom> Symplist = patient.getSymptomsDList();
        Node<Symptom> current = Symplist.getDummy().next;
        while (current != Symplist.getDummy()) {
            if (current.data.getSymptom_Description().equalsIgnoreCase(sympDescr)) {
            	Symplist.delete(current);
                return true; 
            }
            current = current.next;
        }
        return false; 
        }

        

           

            	

            

       


             

           

     
}