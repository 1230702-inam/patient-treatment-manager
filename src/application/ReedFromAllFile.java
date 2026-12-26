package application;

import java.io.BufferedReader;
import java.io.FileReader;

public class ReedFromAllFile {
	//helper class
	//هاد الكلاس بس بيقرا من الملفات وبياخد الملعوامات عسان يخززنها بالليست المناسبة ل هاي الاوبجكت 
	private DoublyLinkedList<Patient> allPatientsList;
    private DoublyLinkedList<Condition> allConditionsList;
    private DoublyLinkedList<Treatment> allTreatmentsList;
    private DoublyLinkedList<Medication> allMedicationsList;
    
    
    
    public ReedFromAllFile(DoublyLinkedList<Patient> allPatientsList, DoublyLinkedList<Condition> allConditionsList,
			DoublyLinkedList<Treatment> allTreatmentsList, DoublyLinkedList<Medication> allMedicationsList) {
		super();
		this.allPatientsList = allPatientsList;
		this.allConditionsList = allConditionsList;
		this.allTreatmentsList = allTreatmentsList;
		this.allMedicationsList = allMedicationsList;
	}




	public void readPatientsFile(String fileName) {

        try {
            BufferedReader read = new BufferedReader(new FileReader("src/application/" + fileName));
            
            String line = read.readLine();
            while (line != null) {

                String[] parts = line.split(",");
                int idPatient = Integer.parseInt(parts[0]);
                String namePatient = parts[1];
                int agePatient = Integer.parseInt(parts[2].trim());
                String conditionPatient = parts[3];
                // نعمل اوبجكت من هاي المعلوامات 
                Patient objPatient = new Patient(idPatient, namePatient, agePatient, conditionPatient);
                allPatientsList.add(objPatient);   // اضافتو ل الليست الكبيرة
                line = read.readLine();
            }
            read.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    
    
    public void readConditionsFile(String fileName) {
        try {
        	BufferedReader read = new BufferedReader(new FileReader("src/application/" + fileName));
            
            String line = read.readLine();
            while (line != null) {
                String[] parts = line.split("\\|");

                
                String conditionName = parts[0];
                Condition condition = new Condition(conditionName);//هون عملنا الاوبجكت لهاي الكندشن 

                
                String [] temp = parts[1].split(",");
                for (int i = 0; i < temp.length; i++) {
                    condition. getCondTreatments_take().add(temp[i]);
                }
                
                String[] temp1 = parts[2].split(",");
                for (int i = 0; i < temp1.length; i++) {
                    condition.getCondMedications_take().add(temp1[i]);
                }
         
              
                
                allConditionsList.add(condition);//add it to الاري الكبيرة 
                line = read.readLine();//يقرا من السطر البعدها 
            }
           read.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
     //what in file  tretement------>patientID | treatmentName | date
    //يعني نود معين (مريض ) اخد دواء بفتره كذا  بس هيك 
    public void readTreatmentsFile(String fileName) {

        try {
        	BufferedReader read = new BufferedReader(new FileReader("src/application/" + fileName));
            
            String line = read.readLine();
              while (line != null) {
                String[] parts = line.split(",");

                String treatmentID = parts[0].trim();
                int patientID = Integer.parseInt(parts[1].trim());
                String type = parts[2].trim();
                String startDate = parts[3].trim();
                String endDate = parts[4].trim();

                Treatment treatment = new Treatment(treatmentID, type, startDate, endDate);
                allTreatmentsList.add(treatment);

                //هسا عشان نضيف التريتمنت بدي ادور على الايدي الي بدي ضفلو هاد التريتمنت ب الاري تبع البيشنت 
                Node<Patient> curr = allPatientsList.getDummy().next;

                while (curr != allPatientsList.getDummy()) {
                      if (curr.data.getPatientID() == patientID) {
                            curr.data.getTreatmentsDList().add(treatment);

                        break; 
                    }
                    curr = curr.next;
                }
                line = read.readLine();
            }

            read.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void readMedicationsFile(String fileName) {
        try {
        	BufferedReader read = new BufferedReader(new FileReader("src/application/" + fileName));
            
            String line = read.readLine();

            while (line != null) {
                String[] parts = line.split(",");

                String medicationID = parts[0].trim();
                int patientID = Integer.parseInt(parts[1].trim());
                String medicationName = parts[2].trim();
                String dosage = parts[3].trim();
                String frequency = parts[4].trim();

                Medication medication = new Medication(medicationID, medicationName, dosage, frequency);
                allMedicationsList.add(medication);

                Node<Patient> curr = allPatientsList.getDummy().next;

                while (curr != allPatientsList.getDummy()) {
                    if (curr.data.getPatientID() == patientID) {
                        curr.data.getMedicationsDList().add(medication);
                        break;
                    }
                    curr = curr.next;
                }

                line = read.readLine();
            }

            read.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
