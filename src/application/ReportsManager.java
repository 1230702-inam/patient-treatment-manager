package application;

public class ReportsManager {

    private DoublyLinkedList<Condition> allConditionsList;
    private DoublyLinkedList<Patient> allPatientsList;
    private SortingBy sorter;

    public ReportsManager(DoublyLinkedList<Condition> allConditionsList,
                          DoublyLinkedList<Patient> allPatientsList) {

        this.allConditionsList = allConditionsList;
        this.allPatientsList = allPatientsList;
        sorter = new SortingBy(); //نستخدمه لترتيب الحالات
    }


    //Report A Condition Summary Report
    public DoublyLinkedList<String> conditionSummaryReport() {

        DoublyLinkedList<String> report = new DoublyLinkedList<>();

        sorter.sortConditionsByName(allConditionsList);

        Node<Condition> curr = allConditionsList.getDummy().next;
//وايل لوب تمرق ع كل الحلات عشان نشوف 
        while (curr != allConditionsList.getDummy()) {
            
            Condition c = curr.data;
            String condName = c.getCondName();

            //عدد البيشنت الي عندهم هاي الحالة 
            int countPatients = 0;

            Node<Patient> p = allPatientsList.getDummy().next;
            while (p != allPatientsList.getDummy()) {

                if (p.data.getCondition().equalsIgnoreCase(condName)) {
                    countPatients++;
                }
                p = p.next;
            }
//تجميع التريتمنتس ل هاي الحالة 
            String treatmentsList = "";
            Node<String> t = c.getCondTreatments_take().getDummy().next;

            while (t != c.getCondTreatments_take().getDummy()) {
                treatmentsList += t.data;

                if (t.next != c.getCondTreatments_take().getDummy())
                    treatmentsList += ", ";

                t = t.next;
            }
//نجمع الادوية 
            String medsList = "";
            Node<String> m = c.getCondMedications_take().getDummy().next;

            while (m != c.getCondMedications_take().getDummy()) {
                medsList += m.data;

                if (m.next != c.getCondMedications_take().getDummy())
                    medsList += ", ";

                m = m.next;
            }

            String Finaly = "";
            Finaly += "Condition: " + condName + "\n";
            Finaly += "Patients Count: " + countPatients + "\n";
            Finaly += "Treatments: " + treatmentsList + "\n";
            Finaly += "Medications: " + medsList + "\n";
            Finaly += "*****************************************";

            report.add(Finaly);

            curr = curr.next;
        }

        return report;
    }
    
  //تقرير B: تقرير علاجات وأدوية كل مريض
    public DoublyLinkedList<String> patientTreatmentReport() {

        DoublyLinkedList<String> report = new DoublyLinkedList<>();

        //نرتب المرضى مرة وحدة بس
        sorter.sortPatientsByName(allPatientsList);

        //نبلش نمشي على كل مريض
        Node<Patient> curr = allPatientsList.getDummy().next;

        while (curr != allPatientsList.getDummy()) {

            Patient p = curr.data;

            //نجمع العلاجات
            String treatments = "";
            Node<Treatment> tNode = p.getTreatmentsDList().getDummy().next;

            while (tNode != p.getTreatmentsDList().getDummy()) {

                treatments += tNode.data.getTreatmentType();

                if (tNode.next != p.getTreatmentsDList().getDummy())
                    treatments += ", ";

                tNode = tNode.next;
            }

            //نجمع الادوية
            String medications = "";
            Node<Medication> mNode = p.getMedicationsDList().getDummy().next;

            while (mNode != p.getMedicationsDList().getDummy()) {

                medications += mNode.data.getMedicationName();

                if (mNode.next != p.getMedicationsDList().getDummy())
                    medications += ", ";

                mNode = mNode.next;
            }

            //نجهز نص التقرير لهذا المريض
            String txt = "";
            txt += "Patient: " + p.getName() + "\n";
            txt += "Condition: " + p.getCondition() + "\n";
            txt += "Treatments: " + treatments + "\n";
            txt += "Medications: " + medications + "\n";
            txt += "-----------------------------------";

            //نضيفه للريبورت
            report.add(txt);

            curr = curr.next;
        }

        return report;
    }

    
    
    
   // Report C  Medication Adherence
    public DoublyLinkedList<String> medicationAdherenceReport() {

        DoublyLinkedList<String> report = new DoublyLinkedList<>();

        //نرتّب المرضى حسب الاسم
        sorter.sortPatientsByName(allPatientsList);

        Node<Patient> curr = allPatientsList.getDummy().next;

        while (curr != allPatientsList.getDummy()) {

            Patient p = curr.data;

            Node<Medication> medication = p.getMedicationsDList().getDummy().next;

            while (medication!= p.getMedicationsDList().getDummy()) {

                Medication M = medication.data;
//text evry line
                String text = "";
                text += "Patient: " + p.getName() + "\n";
                text += "Medication: " + M.getMedicationName() + "\n";
                text += "Frequency: " + M.getMedicationFrequency() + "\n";
                text += "-------------------------------------";

                report.add(text);

                medication = medication.next;
            }

            curr = curr.next;
        }

        return report;
    }

}
