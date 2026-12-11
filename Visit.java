import java.time.LocalDate;

public abstract class Visit {
	//Visit attributes
	private LocalDate visitDate;
	private String symptoms;
	private String diagnosis;
	private Clinic clinic ;
	//constructor
	public Visit (LocalDate date , String s , String d , Clinic c) {
		visitDate = date;
		symptoms =s;
		diagnosis = d;
		clinic = c;
	}
	//setters and getters
	public LocalDate getvisitDate () {
		return visitDate;
	}
	public void setvisitDate (LocalDate s) {
		visitDate = s;
		System.out.println ("visit date set to " + s.toString());
	}
	public String getSymptoms () {
		return symptoms;
	}
	public void setSymptoms (String p) {
		symptoms = p;
		System.out.println ("symptoms set to " + p);
	}
	public String getDiagnosis () {
		return diagnosis;
	}
	public void setDiagnosis (String p) {
		diagnosis = p;
		System.out.println ("diagnosis set to " + p);
	}
	public Clinic getClinic () {
		return clinic;
	}
	public void setClinic (Clinic p) {
		clinic = p;
		System.out.println ("clinic set to " + p);
	}
}
