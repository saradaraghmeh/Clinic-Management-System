import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

import javafx.application.*;
import javafx.stage.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
public class Main extends Application {
	public static void main (String [] args) {
		launch(args);
	}

	@Override
	public void start(Stage primaryStage) throws Exception {
		
		//controls to get the patient info
		
		Label lpatient = new Label("Patient info :");
		
		Label lname = new Label ("name :");
		TextField tname = new TextField();
		
		Label birthdate = new Label ("Date of Birth :(year-month-day ,,, example : \"2026-01-25\")");
		TextField tbirth = new TextField();
		
		Label lgender = new Label ("gender :");
		TextField tgender = new TextField();
		
		Label lcity = new Label ("city :");
		TextField tcity = new TextField();
		
		Label loccupation = new Label ("occupation :");
		TextField toccupation = new TextField();
		
		CheckBox cbinsurance = new CheckBox("has insurance ?");
		
		//controls to get visit info
		
		Label lvisit = new Label("Visit info :");
		
		Label visitdate = new Label ("Visit date :(year-month-day ,,, example : \"2026-01-25\")");
		TextField tvdate = new TextField();
		
		Label lsymptoms = new Label ("symptoms :");
		TextField tsymptoms = new TextField();
		
		Label ldiagnosis = new Label ("diagnosis :");
		TextField tdiagnosis = new TextField();
		
		Label lbodyPart = new Label ("bodyPart :");
		TextField tbodyPart = new TextField();
		
		Label lseverity = new Label ("severity :");
		TextField tseverity = new TextField();
		
		//controls to get clinic info
		
		Label lclinic = new Label("Clinic info :");
		
		Label lclinicname = new Label ("clinic name :");
		TextField tclinicname = new TextField();
		
		Label llocation = new Label ("location :");
		TextField tlocation = new TextField();
		
		Label ltelephone = new Label ("telephone :");
		TextField ttelephone = new TextField();
		
		

		//button to create patient object and add it to the file
				Button add = new Button ("add patient");
				add.setOnAction(e->{
					//check empty controls
					if (tname.getText().isEmpty() ||tbirth.getText().isEmpty() ||tvdate.getText().isEmpty() ||tclinicname.getText().isEmpty()) {
						    System.out.println("some riquired fields are empty");
					}
					String name = tname.getText();
					LocalDate birth = null;
					try {
						birth = LocalDate.parse(tbirth.getText());
					}
					catch (Exception ex) {
						System.out.println("error");
						birth = null;
					}
					String gender = tgender.getText();
					String city = tcity.getText();
					String occupation = toccupation.getText();
					boolean insurance = cbinsurance.isDisable();
					
					String clinicName = tclinicname.getText();
					String location = tlocation.getText();
					String telephone = ttelephone.getText();
					
					//create Clinic object first
					Clinic c = new Clinic(clinicName , location , telephone);
					LocalDate visitDate = null;
					try {
					visitDate = LocalDate.parse(tvdate.getText());
					}
					catch (Exception ex) {
						System.out.println("error");
						visitDate = null;
					}
					String symptoms = tsymptoms.getText();
					String diagnosis = tdiagnosis.getText();
					String bodyPart = tbodyPart.getText();
					String severity = tseverity.getText();
					
					//create Incident object and save it in an ArrayList
					Incident i = new Incident (visitDate , symptoms , diagnosis , c , bodyPart , severity);
					ArrayList <Visit> v = new ArrayList <> (1);
					v.add(i);
					//create Patient object
					Patient p = new Patient (name , birth , gender , city , occupation , insurance , v);
					//create FileManager object and call savePatientVisit method to save data
					FileManager fm = new FileManager();
					try {
						fm.savePatientVisit(p);
					} catch (IOException e1) {
						e1.printStackTrace();
					}
				});
		
		//button to clear all form data		
			Button clear = new Button ("clear");
			clear.setOnAction(e-> {
				tname.clear();
				tbirth.clear();
				tgender.clear();
				tcity.clear();
				toccupation.clear();
				tvdate.clear();
				tsymptoms.clear();
				tdiagnosis.clear();
				tclinicname.clear();
				tlocation.clear();
				ttelephone.clear();
				cbinsurance.setSelected(false);
			});
		

		GridPane p = new GridPane ();
		//Patient info
		p.add(lpatient, 0, 0);

		p.add(lname, 0, 1);
		p.add(tname, 1, 1);

		p.add(birthdate, 0, 2);
		p.add(tbirth, 1, 2);

		p.add(lgender, 0, 3);
		p.add(tgender, 1, 3);

		p.add(lcity, 0, 4);
		p.add(tcity, 1, 4);

		p.add(loccupation, 0, 5);
		p.add(toccupation, 1, 5);

		p.add(lvisit, 0, 6);

		p.add(visitdate, 0, 7);
		p.add(tvdate, 1, 7);

		p.add(lsymptoms, 0, 8);
		p.add(tsymptoms, 1, 8);

		p.add(ldiagnosis, 0, 9);
		p.add(tdiagnosis, 1, 9);

		//Incident info
		p.add(lbodyPart, 0, 10);
		p.add(tbodyPart, 1, 10);

		p.add(lseverity, 0, 11);
		p.add(tseverity, 1, 11);

		//Clinic info
		p.add(lclinic, 0, 12);

		p.add(lclinicname, 0, 13);
		p.add(tclinicname, 1, 13);

		p.add(llocation, 0, 14);
		p.add(tlocation, 1, 14);

		p.add(ltelephone, 0, 15);
		p.add(ttelephone, 1, 15);
		
		//adding buttons
		
		p.add(add, 0, 16);
		p.add(clear, 1, 16);
		//creating scene and setting it
		Scene s = new Scene (p , 800 , 450);
		primaryStage.setScene(s);
		primaryStage.setTitle("project 2");
		primaryStage.show();
	}
}
