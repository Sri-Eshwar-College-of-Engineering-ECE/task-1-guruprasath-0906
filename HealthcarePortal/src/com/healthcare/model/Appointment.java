package com.healthcare.model;

public class Appointment {

    private int appointmentId;
    private int patientId;
    private String doctorName;
    private String date;

    public Appointment(int appointmentId, int patientId, String doctorName, String date) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorName = doctorName;
        this.date = date;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public int getPatientId() {
        return patientId;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public String getDate() {
        return date;
    }

    public void displayAppointment() {
        System.out.println("Appointment ID: " + appointmentId);
        System.out.println("Patient ID: " + patientId);
        System.out.println("Doctor: " + doctorName);
        System.out.println("Date: " + date);
        System.out.println("---------------------------");
    }
}
