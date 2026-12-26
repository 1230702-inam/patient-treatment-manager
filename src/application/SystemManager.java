package application;

//هاد الكلاس بس عشان نربط كل الشغل مع بعض
public class SystemManager {

    //كل الكلاسات اللي اشتغلنا عليها
    public ManagerPatient mp;
    public ConditionManager mc;
    public SortingBy sorter;
    public ReportsManager rm;
    public ReedFromAllFile read;

    //الليستات الأساسية للنظام كلها هون
    public DoublyLinkedList<Patient> allPatientsList;
    public DoublyLinkedList<Condition> allConditionsList;
    public DoublyLinkedList<Treatment> allTreatmentsList;
    public DoublyLinkedList<Medication> allMedicationsList;


    public SystemManager() {
        allPatientsList = new DoublyLinkedList<>();
        allConditionsList = new DoublyLinkedList<>();
        allTreatmentsList = new DoublyLinkedList<>();
        allMedicationsList = new DoublyLinkedList<>();

        
        mp = new ManagerPatient(allPatientsList, allConditionsList, allTreatmentsList, allMedicationsList);
        mc = new ConditionManager(allConditionsList, allPatientsList);
        sorter = new SortingBy();
        rm = new ReportsManager(allConditionsList, allPatientsList);

        read = new ReedFromAllFile(allPatientsList, allConditionsList, allTreatmentsList, allMedicationsList);

        loadAllFiles();
    }


    private void loadAllFiles() {
    	read.readPatientsFile("patients.txt");
    	read.readConditionsFile("conditions.txt");
    	read.readTreatmentsFile("treatments.txt");
    	read.readMedicationsFile("medications.txt");
    }

}
