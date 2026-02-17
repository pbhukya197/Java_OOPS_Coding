package com.hospital;

import java.time.LocalDateTime;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Clinic surgery = new Clinic("Surgery", "Dr.TakGopal");
		Clinic cardiology = new Clinic("Cardiology", "Dr. Brown");
		Clinic nephrologist = new Clinic("Nephrology", "Dr.M V Rao");
		
		Patient p1 = new Patient("Raj", "Tella", 1990, surgery, 101);
        Patient p2 = new Patient("Ravi", "Kumar", 1985, cardiology, 202);
        Patient p3 = new Patient("Praveen", "Bhukya", 2004, nephrologist, 303);
        
        p1.addmeasurement(38.5, new Measurement(38.5, LocalDateTime.now()));
        p1.addmeasurement(39.2, new Measurement(39.2, LocalDateTime.now()));
        
        p2.addmeasurement(37.1, new Measurement(37.1, LocalDateTime.now()));
        p2.addmeasurement(38.0, new Measurement(38.0, LocalDateTime.now()));
        
        p3.addmeasurement(40.1, new Measurement(40.1, LocalDateTime.now()));
        p3.addmeasurement(42.0, new Measurement(42.0, LocalDateTime.now()));
        
        System.out.println("Initial Patient Information");
        p1.display();
        p2.display();
        p3.display();
        
     //  Change clinic director
        surgery.setDirector_name("Dr. Williams");
        nephrologist.setDirector_name("Dr. Sujeeth Reddy");
        
     //  Move patient to another clinic
        p1.changeClinic(cardiology);
        p3.changeClinic(surgery);
        
     // 7️⃣ Display updated info
        System.out.println("After Updates");
        p1.display();
        p2.display();
        p3.display();
	}

}
