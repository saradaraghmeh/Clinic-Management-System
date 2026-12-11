import java.time.LocalDate;

public class Incident extends Visit {
	// Incident attributes
	private String bodyPart;
	private String severity;
	//constructor
	public Incident(LocalDate date, String s, String d, Clinic c , String b , String v) {
		super(date, s, d, c);
		bodyPart = b;
		severity = v;
	}
	//setters and getters
	public String getBodyPart () {
		return bodyPart;
	}
	public void setBodyPart (String p) {
		bodyPart = p;
		System.out.println ("body part set to " + p);
	}
	public String getSeverity () {
		return severity;
	}
	public void setSeverity (String s) {
		severity = s;
		System.out.println ("severity set to " + s);
	}
}
