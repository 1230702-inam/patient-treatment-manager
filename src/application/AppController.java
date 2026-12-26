package application;

public class AppController {

    //الليستات الأساسية
    public DoublyLinkedList<Patient> allPatients;
    public DoublyLinkedList<Condition> allConditions;
    public DoublyLinkedList<Treatment> allTreatments;
    public DoublyLinkedList<Medication> allMedications;

    //المانجرز (
    public ManagerPatient patientManager;
    public ConditionManager conditionManager;
    public SortingBy sorter;
    public ReportsManager reportsManager;

    //قارئ الملفات
    public ReedFromAllFile fileReader;

    //الكونستركتر: أول ما نعمل اوبجكت من AppController
    public AppController() {

        //ننشئ الليستات
        allPatients = new DoublyLinkedList<>();
        allConditions = new DoublyLinkedList<>();
        allTreatments = new DoublyLinkedList<>();
        allMedications = new DoublyLinkedList<>();

        //ننشئ كل المانجرز
        patientManager = new ManagerPatient(allPatients, allConditions, allTreatments, allMedications);
        conditionManager = new ConditionManager(allConditions, allPatients);
        sorter = new SortingBy();
        reportsManager = new ReportsManager(allConditions, allPatients);

        //قارئ الملفات
        fileReader = new ReedFromAllFile(allPatients, allConditions, allTreatments, allMedications);

        loadAllFiles();
    }

    //ميثود تحميل كل الملفات
    private void loadAllFiles() {
        fileReader.readPatientsFile("patients.txt");
        fileReader.readConditionsFile("conditions.txt");
        fileReader.readTreatmentsFile("treatments.txt");
        fileReader.readMedicationsFile("medications.txt");
    }

    public int getPatientsCount() {
        return allPatients.getSize();
    }
}
