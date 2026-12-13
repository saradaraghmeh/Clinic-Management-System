
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;

public class Main extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {

        GridPane p = new GridPane();
        p.setPadding(new Insets(15));
        p.setHgap(12);
        p.setVgap(10);

        // Patient info
        Label lpatient = new Label("Patient info:");

        TextField tname = new TextField();
        TextField tbirth = new TextField();
        TextField tgender = new TextField();
        TextField tcity = new TextField();
        TextField toccupation = new TextField();

        CheckBox cbinsurance = new CheckBox("Has insurance?");

        // Visit info
        Label lvisit = new Label("Visit info:");

        TextField tvdate = new TextField();
        TextField tsymptoms = new TextField();
        TextField tdiagnosis = new TextField();
        TextField tbodyPart = new TextField();
        TextField tseverity = new TextField();

        // Clinic info
        Label lclinic = new Label("Clinic info:");

        TextField tclinicname = new TextField();
        TextField tlocation = new TextField();
        TextField ttelephone = new TextField();

        // Status label for warnings and messages
        Label status = new Label();
        status.setWrapText(true);

        // Add patient button
        Button add = new Button("Add patient");

        add.setOnAction(e -> {

            // Check required fields
            if (tname.getText().isBlank() ||
                tbirth.getText().isBlank() ||
                tvdate.getText().isBlank() ||
                tclinicname.getText().isBlank()) {

                status.setText("Warning: Please fill in all required fields.");
                return;
            }

            LocalDate birth;
            LocalDate visitDate;

            try {
                birth = LocalDate.parse(tbirth.getText());
                visitDate = LocalDate.parse(tvdate.getText());
            } catch (Exception ex) {
                status.setText("Error: Enter dates in YYYY-MM-DD format.");
                return;
            }

            String name = tname.getText();
            String gender = tgender.getText();
            String city = tcity.getText();
            String occupation = toccupation.getText();

            // Correct checkbox method
            boolean insurance = cbinsurance.isSelected();

            String clinicName = tclinicname.getText();
            String location = tlocation.getText();
            String telephone = ttelephone.getText();

            Clinic c = new Clinic(clinicName, location, telephone);

            String symptoms = tsymptoms.getText();
            String diagnosis = tdiagnosis.getText();
            String bodyPart = tbodyPart.getText();
            String severity = tseverity.getText();

            Incident i = new Incident(
                visitDate, symptoms, diagnosis, c, bodyPart, severity
            );

            ArrayList<Visit> v = new ArrayList<>();
            v.add(i);

            Patient patient = new Patient(
                name, birth, gender, city, occupation, insurance, v
            );

            FileManager fm = new FileManager();

            try {
                fm.savePatientVisit(patient);
                status.setText("Patient saved successfully!");
            } catch (IOException ex) {
                status.setText("Error saving patient: " + ex.getMessage());
            }
        });

        // Clear button
        Button clear = new Button("Clear");

        clear.setOnAction(e -> {
            tname.clear();
            tbirth.clear();
            tgender.clear();
            tcity.clear();
            toccupation.clear();
            tvdate.clear();
            tsymptoms.clear();
            tdiagnosis.clear();
            tbodyPart.clear();
            tseverity.clear();
            tclinicname.clear();
            tlocation.clear();
            ttelephone.clear();
            cbinsurance.setSelected(false);
            status.setText("");
        });

        // Add controls to GridPane
        p.add(new Label("Patient info:"), 0, 0, 2, 1);

        p.add(new Label("Name:"), 0, 1);
        p.add(tname, 1, 1);

        p.add(new Label("Date of birth (YYYY-MM-DD):"), 0, 2);
        p.add(tbirth, 1, 2);

        p.add(new Label("Gender:"), 0, 3);
        p.add(tgender, 1, 3);

        p.add(new Label("City:"), 0, 4);
        p.add(tcity, 1, 4);

        p.add(new Label("Occupation:"), 0, 5);
        p.add(toccupation, 1, 5);

        p.add(cbinsurance, 1, 6);

        p.add(new Label("Visit info:"), 0, 7, 2, 1);

        p.add(new Label("Visit date (YYYY-MM-DD):"), 0, 8);
        p.add(tvdate, 1, 8);

        p.add(new Label("Symptoms:"), 0, 9);
        p.add(tsymptoms, 1, 9);

        p.add(new Label("Diagnosis:"), 0, 10);
        p.add(tdiagnosis, 1, 10);

        p.add(new Label("Body part:"), 0, 11);
        p.add(tbodyPart, 1, 11);

        p.add(new Label("Severity:"), 0, 12);
        p.add(tseverity, 1, 12);

        p.add(new Label("Clinic info:"), 0, 13, 2, 1);

        p.add(new Label("Clinic name:"), 0, 14);
        p.add(tclinicname, 1, 14);

        p.add(new Label("Location:"), 0, 15);
        p.add(tlocation, 1, 15);

        p.add(new Label("Telephone:"), 0, 16);
        p.add(ttelephone, 1, 16);

        p.add(add, 0, 17);
        p.add(clear, 1, 17);

        p.add(status, 0, 18, 2, 1);

        // Make the form scrollable
        ScrollPane scroll = new ScrollPane(p);
        scroll.setFitToWidth(true);

        Scene s = new Scene(scroll, 800, 600);

        primaryStage.setScene(s);
        primaryStage.setTitle("Clinic Management System");
        primaryStage.show();
    }
}
