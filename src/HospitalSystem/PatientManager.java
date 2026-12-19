package HospitalSystem;

import java.util.ArrayList;

public class PatientManager {
	public Patient searchByPatientID(ArrayList<Patient> patientList, String PatientID) {

		for (int i = 0; i < patientList.size(); i++) {
			if (patientList.get(i).getPatientID().equals(PatientID)) {
				return patientList.get(i);
			}
		}
		return null;
	}

	public Patient[] searchByPatientName(ArrayList<Patient> patientList, String PatientFirstName,
			String PatientLastName) {

		int j = 0;
		Patient matches[] = new Patient[patientList.size()];
		for (int i = 0; i < patientList.size(); i++) {
			if (patientList.get(i).getPatientFirstName().equals(PatientFirstName)) {
				if (patientList.get(i).getPatientLastName().equals(PatientLastName)) {
					matches[j] = patientList.get(i);
					j++;
				}
			}
		}
		return matches;
	}

	public Patient[] searchByPatientRoomNumber(ArrayList<Patient> patientList, String roomNumber) {
		int j = 0;
		Patient matches[] = new Patient[patientList.size()];
		for (int i = 0; i < patientList.size(); i++) {
			if (patientList.get(i).getPatientRoomNumber().equals(roomNumber)) {
				matches[j] = patientList.get(i);
				j++;
			}
		}
		return matches;
	}

	public Patient[] searchByConditionSeverity(ArrayList<Patient> patientList, ConditionSeverity conditionSeverity) {
		int j = 0;
		Patient matches[] = new Patient[patientList.size()];
		for (int i = 0; i < patientList.size(); i++) {
			if (patientList.get(i).getConditionSeverity() == conditionSeverity) {
				matches[j] = patientList.get(i);
				j++;
			}
		}
		return matches;
	}

	public Patient[] searchByPatientDiagnosis(ArrayList<Patient> patientList, String diagnosis) {
		int j = 0;
		Patient matches[] = new Patient[patientList.size()];
		for (int i = 0; i < patientList.size(); i++) {
			if (patientList.get(i).getPatientDiagnosis().equals(diagnosis)) {
				matches[j] = patientList.get(i);
				j++;
			}
		}
		return matches;
	}

	public Patient[] searchByAdmissionDate(ArrayList<Patient> patientList, String admissionDate) {
		int j = 0;
		Patient matches[] = new Patient[patientList.size()];
		for (int i = 0; i < patientList.size(); i++) {
			if (patientList.get(i).getPatientAdmissionDate().equals(admissionDate)) {
				matches[j] = patientList.get(i);
				j++;
			}
		}
		return matches;
	}

	public boolean admitPatient(ArrayList<Patient> patientList, String patientFirstName, String patientLastName,
			double patientWeight, String patientBloodType, String patientAllergies, int patientBirthYear,
			String patientDiagnosis, ConditionSeverity conditionSeverity) {

		patientList.add(new Patient(patientFirstName, patientLastName, patientWeight, patientBloodType,
				patientAllergies, patientBirthYear, patientDiagnosis, conditionSeverity));
		return true;
	}

	public boolean dismissPatient(ArrayList<Patient> patientList, String patientID) {

		if (patientList.contains(searchByPatientID(patientList, patientID))) {
			patientList.remove(patientList.indexOf(searchByPatientID(patientList, patientID)));
			return true;
		}

		return false;
	}

	public boolean editPatientDetails(ArrayList<Patient> patientList, String patientID, String diagnosis,
			ConditionSeverity severity, String notes) {
		Patient patient = searchByPatientID(patientList, patientID);

		if (patient == null) {
			return false;
		}

		patient.setPatientCondition(diagnosis);
		patient.setConditionSeverity(severity);
		patient.setAdditionalNotes(notes);
		return true;
	}
}
