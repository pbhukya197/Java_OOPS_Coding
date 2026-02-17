package com.hospital;

import java.time.LocalDateTime;

public class Measurement {
	
	private double patient_temp;
	private LocalDateTime datetime;
	
	public Measurement(double patient_temp,LocalDateTime datetime) {
		this.patient_temp = patient_temp;
		this.datetime = datetime;
	}
	
	public double getPatienttemp() {
		return patient_temp;
	}
	
	public LocalDateTime dateTime() {
		return datetime;
	}
	
}
