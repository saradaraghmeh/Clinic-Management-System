import java.time.LocalDate;
import java.util.*;
public class Patient {
	//Patient attributes
	private String name;
	private LocalDate DateOfBirth;
	private String gender;
	private String city;
	private String occupation;
	private boolean insurance;
	private ArrayList <Visit> visits;
	//constructor
	public Patient (String n , LocalDate d , String g , String c , String o , boolean in , ArrayList <Visit> v) {
		name = n;
		DateOfBirth = d;
		gender = g;
		city = c;
		occupation = o;
		insurance = in;
		visits = v;
	}
	//setters and getters
	public String getPatientName () {
		return name;
	}
	public void setPatientName (String p) {
		name = p;
		System.out.println ("patient name set to " + p);
	}
	public LocalDate getDateOfBirth () {
		return DateOfBirth;
	}
	public void setDateOfBirth (LocalDate s) {
		DateOfBirth = s;
		System.out.println ("date of birth set to " + s.toString());
	}
	public String getGender () {
		return gender;
	}
	public void setGender (String p) {
		gender = p;
		System.out.println ("patient gender set to " + p);
	}
	public String getCity () {
		return city;
	}
	public void setCity (String p) {
		city = p;
		System.out.println ("patient city set to " + p);
	}
	public String getOccupation () {
		return occupation;
	}
	public void setOccupation (String p) {
		occupation = p;
		System.out.println ("patient occupation set to " + p);
	}
	public boolean getInsurance () {
		return insurance;
	}
	public void setInsurance (boolean p) {
		insurance = p;
		System.out.println ("patient insurance set to " + p);
	}
	public ArrayList <Visit> getVisits () {
		return visits;
	}
	public void setVisits (ArrayList <Visit> v) {
		visits = v;
		System.out.println ("visits set successfullt");
	}
}
