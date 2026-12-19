package HospitalSystem;
import java.util.Random;
import java.util.ArrayList;
import java.time.LocalDate;

public class Patient {
	
	private String patientID;
	private String patientFirstName;
	private String patientLastName;
	private String patientDiagnosis;
	private String patientBloodType;
	private String patientAllergies;
	private ConditionSeverity conditionSeverity;
	private String patientAdmissionDate;
	private double patientWeight;
	private int patientBirthYear;
	private int patientAge;
	private String patientRoomNumber;
	private String additionalNotes;

	public static int totalPatients;
	public static ArrayList<String> registeredPatientIDs = new ArrayList<>();
	
public Patient() { //empty constructor
	
}
public Patient( // constructor without additional notes
		String patientFirstName, String patientLastName,
		double patientWeight, String patientBloodType, 
		String patientAllergies, int patientBirthYear,
		String patientDiagnosis, ConditionSeverity conditionSeverity) {
	
	String temp = newID();
	this.patientID = temp;
	registeredPatientIDs.add(temp);
	temp = null;
	
	this.patientFirstName = patientFirstName;
	this.patientLastName = patientLastName;
	this.patientWeight = patientWeight;
	this.patientBirthYear = patientBirthYear;
	this.patientDiagnosis = patientDiagnosis;
	this.setPatientAllergies(patientAllergies);
	this.setPatientBloodType(patientBloodType);
	this.setConditionSeverity(conditionSeverity);
	patientAge = LocalDate.now().getYear() - patientBirthYear;
	
	StringBuilder tempTwo = new StringBuilder();
	tempTwo.append(LocalDate.now().getDayOfMonth() + "/");
	tempTwo.append(LocalDate.now().getMonthValue() + "/");
	tempTwo.append(LocalDate.now().getYear());
	patientAdmissionDate = tempTwo.toString();
	tempTwo = null;
	totalPatients++;
}
public Patient( //constructor with additional notes
		String patientFirstName, String patientLastName,
		double patientWeight, String patientBloodType,
		String patientAllergies, int patientBirthYear, 
		String patientDiagnosis, ConditionSeverity conditionSeverity, 
		String additionalNotes) {
	
	String temp = newID();
	this.patientID = temp;
	registeredPatientIDs.add(temp);
	temp = null;
	
	this.patientFirstName = patientFirstName;
	this.patientLastName = patientLastName;
	this.patientWeight = patientWeight;
	this.patientBirthYear = patientBirthYear;
	this.patientDiagnosis = patientDiagnosis;
	this.setPatientAllergies(patientAllergies);
	this.setPatientBloodType(patientBloodType);
	this.setConditionSeverity(conditionSeverity);
	this.additionalNotes = additionalNotes;
	patientAge = LocalDate.now().getYear() - patientBirthYear;
	
	StringBuilder tempTwo = new StringBuilder();
	tempTwo.append(LocalDate.now().getDayOfMonth() + "/");
	tempTwo.append(LocalDate.now().getMonthValue() + "/");
	tempTwo.append(LocalDate.now().getYear());
	patientAdmissionDate = tempTwo.toString();
	tempTwo = null;
	totalPatients++;
}
public String getPatientID() {
	return patientID;
}
public void setPatientID(String patientID) {
	this.patientID = patientID;
}
public String getPatientFirstName() {
	return patientFirstName;
}
public void setPatientFirstName(String patientFirstName) {
	this.patientFirstName = patientFirstName;
}
public String getPatientLastName() {
	return patientLastName;
}
public void setPatientLastName(String patientLastName) {
	this.patientLastName = patientLastName;
}
public double getPatientWeight() {
	return patientWeight;
}
public void setPatientWeight(double patientWeight) {
	this.patientWeight = patientWeight;
}
public int getPatientBirthYear() {
	return patientBirthYear;
}
public void setPatientBirthYear(int patientBirthYear) {
	this.patientBirthYear = patientBirthYear;
}
public int getPatientAge() {
	return patientAge;
}
public void setPatientAge(int patientAge) {
	this.patientAge = patientAge;
}
public String getPatientAllergies() {
	return patientAllergies;
}
public void setPatientAllergies(String patientAllergies) {
	this.patientAllergies = patientAllergies;
}
public String getPatientDiagnosis() {
	return patientDiagnosis;
}
public void setPatientCondition(String patientDiagnosis) {
	this.patientDiagnosis = patientDiagnosis;
}
public ConditionSeverity getConditionSeverity() {
	return conditionSeverity;
}
public void setConditionSeverity(ConditionSeverity conditionSeverity) {
	this.conditionSeverity = conditionSeverity;
}
public String getPatientBloodType() {
	return patientBloodType;
}
public void setPatientBloodType(String patientBloodType) {
	this.patientBloodType = patientBloodType;
}
public String getAdditionalNotes() {
	return additionalNotes;
}
public void setAdditionalNotes(String additionalNotes) {
	this.additionalNotes = additionalNotes;
}
public String getPatientAdmissionDate() {
	return patientAdmissionDate;
}
public void setPatientAdmissionDate(String patientAdmissionDate) {
	this.patientAdmissionDate = patientAdmissionDate;
}
private static String generateID() {
	 Random random = new Random();
	 StringBuilder id = new StringBuilder();
	 id.append((char) ('A' + random.nextInt(26)));

	 for (int i = 0; i < 6; i++) {
	     id.append(random.nextInt(9) + 1);
	 }

	 return id.toString();
}
private static String newID() {
if(registeredPatientIDs.size() == 0) return generateID();
String temp;
do {
	temp = generateID();
}while(registeredPatientIDs.contains(temp));
return temp;
}
/*void displayPatientInfo() {
	System.out.println("Name: " + getPatientFirstName()+ " " + getPatientLastName());
	System.out.println("ID: " + getPatientID());
	System.out.println("Admission Date: " + getPatientAdmissionDate());
	System.out.println("Blood Type: " + getPatientBloodType());
	System.out.println("Allergies: " + getPatientAllergies());
	System.out.println("Weight: " + getPatientWeight());
	System.out.println("Age: " + getPatientAge());
	System.out.println("Birth Year: " + getPatientBirthYear());
	System.out.println("Diagnosis: " + getPatientDiagnosis());
	System.out.println("Condition: " + getConditionSeverity());
	System.out.println("Additional Notes: " + getAdditionalNotes());
	System.out.println(" ");
}
*/
public String getPatientRoomNumber() {
	return patientRoomNumber;
}
public void setPatientRoomNumber(String patientRoomNumber) {
	this.patientRoomNumber = patientRoomNumber;
}
}
