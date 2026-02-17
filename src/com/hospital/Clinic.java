package com.hospital;

public class Clinic {
	
	private String clinic_name;
	private String director_name;
	
	public Clinic(String clinic_name, String director_name) {
		this.clinic_name = clinic_name;
		this.director_name = director_name;
	}

	//Getter
	public String getClinic_name() {
		return clinic_name;
	}

	public String getDirector_name() {
		return director_name;
	}

	//Setter (important feature)
	public void setDirector_name(String director_name) {
		this.director_name = director_name;
	}
	
}
