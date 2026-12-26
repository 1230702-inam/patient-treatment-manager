package application;

public class SortingBy {
	
	
	public void sortPatientsByName(DoublyLinkedList<Patient> list_SBNP) {

        //لو فاضية او فيها نود واحد يعني ما بدها سورت 
        if (list_SBNP == null || list_SBNP.getSize() <= 1)
            return;

        //نبدأ من ثاني نود
        Node<Patient> curr = list_SBNP.getFirstNode().next;

        while (curr != list_SBNP.getDummy()) {

            //S هو العنصر اللي بدنا نلاقي مكان مناسب إله
            Patient S = curr.data;
            Node<Patient> prev = curr.prev;

            //نرجع لورا طول ما الاسم السابق أكبر من الاسم الحالي
            while (prev != list_SBNP.getDummy() && prev.data.getName().compareToIgnoreCase(S.getName()) > 0) {
                //ننزل داتا النود اللي قبل
                prev.next.data = prev.data;
                prev = prev.prev;
            }

            //نحط الداتا S بالمكان المناسب
            prev.next.data = S;

            //ننتقل للنود البعده
            curr = curr.next;
        }
    }



	 public void sortConditionsByName(DoublyLinkedList<Condition> list_SBCN) {

	        if (list_SBCN == null || list_SBCN.getSize() <= 1)
	            return;
	        Node<Condition> curr = list_SBCN.getFirstNode().next;
	        while (curr != list_SBCN.getDummy()) {
	            Condition S = curr.data;
	            Node<Condition> prev = curr.prev;
	            while (prev != list_SBCN.getDummy() &&  prev.data.getCondName().compareToIgnoreCase(S.getCondName()) > 0) {
	                prev.next.data = prev.data;
	                prev = prev.prev;
	            }
	            prev.next.data = S;
	            curr = curr.next;
	        }
	 }
	        
	        public void sortTreatmentsByType(DoublyLinkedList<Treatment> list_SBTT) {
	            if (list_SBTT == null || list_SBTT.getSize() <= 1)
	                return;

	            Node<Treatment> curr = list_SBTT.getFirstNode().next;

	            while (curr != list_SBTT.getDummy()) {
	                Treatment S = curr.data;
	                Node<Treatment> prev = curr.prev;

	                while (prev != list_SBTT.getDummy() &&  prev.data.getTreatmentType().compareToIgnoreCase(S.getTreatmentType()) > 0) {
	                    prev.next.data = prev.data;
	                    prev = prev.prev;
	                }

	                prev.next.data = S;
	                curr = curr.next;
	            }
	      
}
	        public void sortMedicationsByName(DoublyLinkedList<Medication> listSBMN) {

	            if (listSBMN == null || listSBMN.getSize() <= 1)
	                return;

	            Node<Medication> curr = listSBMN.getFirstNode().next;

	            while (curr != listSBMN.getDummy()) {

	                Medication S = curr.data;
	                Node<Medication> prev = curr.prev;

	                while (prev != listSBMN.getDummy() && prev.data.getMedicationName().compareToIgnoreCase(S.getMedicationName()) > 0) {
	                  
	                    prev.next.data = prev.data;
	                    prev = prev.prev;
	                }

	                prev.next.data = S;

	                curr = curr.next;
	            }
	        }

	        
	      //ترتيب العلاجات حسب تاريخ النهاية EndDate
	        public void sortTreatmentsByEndDate(DoublyLinkedList<Treatment> list) {

	            if (list == null || list.getSize() <= 1)
	                return;

	            Node<Treatment> curr = list.getFirstNode().next;

	            while (curr != list.getDummy()) {

	                Treatment S = curr.data;
	                Node<Treatment> prev = curr.prev;

	                //المقارنة حسب endDate
	                while (prev != list.getDummy() && prev.data.getEndDate().compareTo(S.getEndDate()) > 0) {
	                      
	                    prev.next.data = prev.data;
	                    prev = prev.prev;
	                }
	                prev.next.data = S;
	                curr = curr.next;
	            }
	        }

	      //ترتيب العلاجات حسب تاريخ البداية StartDate
	      public void sortTreatmentsByStartDate(DoublyLinkedList<Treatment> list) {

	          if (list == null || list.getSize() <= 1)
	              return;

	          //نبدأ من ثاني نود في الليست
	          Node<Treatment> curr = list.getFirstNode().next;

	          while (curr != list.getDummy()) {

	              //العلاج اللي بدنا نلاقي مكانه المناسب من ناحية التاريخ
	              Treatment S = curr.data;

	              //نرجع لورا نقارن مع اللي قبلنا
	              Node<Treatment> prev = curr.prev;

	              //نقارن حسب تاريخ البدايةالأصغر يجي بالأول
	              while (prev != list.getDummy() && prev.data.getStartDate().compareTo(S.getStartDate()) > 0) {
	                    
	                  //ننقل داتا اللي قبل لمكان اللي بعده 
	                  prev.next.data = prev.data;
	                  prev = prev.prev;
	              }

	              prev.next.data = S;

	              curr = curr.next;
	          }
	      }

	        
}
