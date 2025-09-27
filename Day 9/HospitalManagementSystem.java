interface MedicalRecord {
    void addRecord(String record);

    void viewRecords();
}

abstract class Patient {
    private String patientId;
    private String name;
    private int age;
    private String diagnosis;
    private String medicalHistory = "";

    public Patient(String patientId, String name, int age, String diagnosis) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.diagnosis = diagnosis;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    protected String getDiagnosis() {
        return diagnosis;
    }

    protected void setMedicalHistory(String history) {
        this.medicalHistory = history;
    }

    protected String getMedicalHistory() {
        return medicalHistory;
    }

    public void getPatientDetails() {
        System.out.println("Patient ID: " + patientId + ", Name: " + name + ", Age: " + age);
    }

    public abstract double calculateBill();
}

class InPatient extends Patient implements MedicalRecord {
    private int daysAdmitted;
    private double dailyRate;
    private String records = "";

    public InPatient(String patientId, String name, int age, String diagnosis, int daysAdmitted, double dailyRate) {
        super(patientId, name, age, diagnosis);
        this.daysAdmitted = daysAdmitted;
        this.dailyRate = dailyRate;
    }

    @Override
    public double calculateBill() {
        return daysAdmitted * dailyRate;
    }

    @Override
    public void addRecord(String record) {
        records += record + "\n";
    }

    @Override
    public void viewRecords() {
        System.out.println("Medical Records for " + getName() + ":\n" + records);
    }
}

class OutPatient extends Patient implements MedicalRecord {
    private double consultationFee;
    private String records = "";

    public OutPatient(String patientId, String name, int age, String diagnosis, double consultationFee) {
        super(patientId, name, age, diagnosis);
        this.consultationFee = consultationFee;
    }

    @Override
    public double calculateBill() {
        return consultationFee;
    }

    @Override
    public void addRecord(String record) {
        records += record + "\n";
    }

    @Override
    public void viewRecords() {
        System.out.println("Medical Records for " + getName() + ":\n" + records);
    }
}

public class HospitalManagementSystem {
    public static void main(String[] args) {
        Patient p1 = new InPatient("P101", "Simran", 25, "Fever", 5, 2000);
        Patient p2 = new OutPatient("P202", "Raghav", 30, "Headache", 500);
        p1.getPatientDetails();
        p2.getPatientDetails();
        System.out.println(p1.getName() + " Bill: " + p1.calculateBill());
        System.out.println(p2.getName() + " Bill: " + p2.calculateBill());
        MedicalRecord m1 = (MedicalRecord) p1;
        MedicalRecord m2 = (MedicalRecord) p2;

        m1.addRecord("Admitted for fever treatment.");
        m1.addRecord("Prescribed antibiotics.");
        m1.viewRecords();

        m2.addRecord("Visited for headache consultation.");
        m2.addRecord("Advised rest and hydration.");
        m2.viewRecords();
    }
}
