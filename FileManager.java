//to use FileWriter and PrintWriter
import java.io.*;

//class FileManager for saving (appending) data on files
public class FileManager  {
	//method savePatientVisit to append data to file result.txt
	public void savePatientVisit(Patient p) throws IOException {
		//creating FileWriter and giving it argument (true) to append file
		FileWriter fw = new FileWriter (new File("result.txt") , true);
		//wrapping it with PrintWriter to use it's functions
		PrintWriter out = new PrintWriter (fw);
		//adding data to file
		out.println( p.getPatientName() + ";" + p.getDateOfBirth() + ";" + p.getGender() + ";" + p.getCity() + ";" + p.getOccupation() + ";" + p.getInsurance() + ";" + p.getVisits().get(0).getvisitDate() + ";" + p.getVisits().get(0).getSymptoms() + ";" + p.getVisits().get(0).getDiagnosis() + ";" + ( (Incident) ( p.getVisits().get(0)) ).getBodyPart() + ";" + ( (Incident) ( p.getVisits().get(0)) ).getSeverity() + ";" + p.getVisits().get(0).getClinic().getClinicName() + ";" + p.getVisits().get(0).getClinic().getLocation() + ";" + p.getVisits().get(0).getClinic().getTelephone() );
		//closing to prevent errors
		out.close();
		fw.close();
}
}
