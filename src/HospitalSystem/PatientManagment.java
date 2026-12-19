package HospitalSystem;

import java.util.ArrayList;

public interface PatientManagment {
	
public Patient searchByPatientID(ArrayList<Patient> patientList);

public Patient[] searchByPatientName(ArrayList<Patient> patientList, String PatientFirstName, String PatientLastName);

public Patient[] searchByPatientRoomNumber(ArrayList<Patient> patientList, String roomNumbe);

public Patient[] searchByConditionSeverity(ArrayList<Patient> patientList, ConditionSeverity conditionSeverity);

public Patient[] searchByPatientDiagnosis(ArrayList<Patient> patientList, String diagnosis);

public Patient[] searchByAdmissionDate(ArrayList<Patient> patientList, String admissionDate);

public boolean admitPatient(ArrayList<Patient> patientList, String patientFirstName, 
		String patientLastName, double patientWeight, String patientBloodType,
		String patientAllergies, int patientBirthYear, String patientDiagnosis,
		ConditionSeverity conditionSeverity);

public boolean dismissPatient(ArrayList<Patient> patientList, String patientID);

public boolean editPatientDetails(ArrayList<Patient> patientList, String patientID, String diagnosis,
		ConditionSeverity severity, String notes);
}
