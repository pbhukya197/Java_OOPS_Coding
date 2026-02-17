package com.hospital;

import java.util.ArrayList;

public class Patient {
	
	private String first_name;
	private String last_name;
	private int year_of_birth;
	private Clinic clinic;
	private int roomno;
	private ArrayList<Measurement> measurements;
	
	public Patient(String first_name,String last_name,int year_of_birth,Clinic clinic,int rromno) {
		this.first_name = first_name;
		this.last_name = last_name;
		this.year_of_birth = year_of_birth;
		this.clinic = clinic;
		this.roomno = rromno;
		this.measurements = new ArrayList<>();
	}
	
	//add measurement
	public void addmeasurement(double patient_temp,Measurement measurement) {
		measurements.add(measurement);
	}
	
	//Get max Tempareture
	public double getmaxtemp() {
		if(measurements.isEmpty()) {
			return 0.0;
		}
		double max = measurements.get(0).getPatienttemp();
		for(Measurement m : measurements) {
			if(m.getPatienttemp() > max) {
				max = m.getPatienttemp();
			}
		}
		return max;
	}
	
	// Move patient to another clinic
	public void changeClinic(Clinic newClinic) {
		this.clinic = newClinic;
	}
	
	//Display Full Info
	public void display() {
		System.out.println("Patient Name: "+first_name+" "+last_name);
		System.out.println("Year of Birth: " + year_of_birth);
		System.out.println("Room Number: " + roomno);
		System.out.println("Clinic: " + clinic.getClinic_name());
		System.out.println("Clinic Director: " + clinic.getDirector_name());
		if(measurements.isEmpty()) {
			System.out.println("No measurements available");
		}
		else {
			System.out.println("Measurements: ");
			for(Measurement m : measurements) {
				System.out.println(
						"Temperature: "+m.getPatienttemp()+
						"°C | Date & Time: "+m.dateTime());
			}
			System.out.println("Max Temperature: " + getmaxtemp());
		}
		System.out.println("------------------------------");
	}
}
