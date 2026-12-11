public class Clinic {
	// Clinic attributes
	private String clinicName;
	private String location;
	private String telephone;
	//constructor
	public Clinic (String n , String l , String t) {
		clinicName = n;
		location = l;
		telephone = t;
	}
	//setters and getters
	public String getClinicName () {
		return clinicName;
	}
	public void setClinicName (String name) {
		clinicName = name;
		System.out.println ("clinic name set to " + name);
	}
	public String getLocation () {
		return location;
	}
	public void setLocation (String l) {
		location = l;
		System.out.println ("location set to " + l);
	}
	public String getTelephone () {
		return telephone;
	}
	public void setTelephone (String t) {
		telephone = t;
		System.out.println ("telephone set to " + t);
	}
}
