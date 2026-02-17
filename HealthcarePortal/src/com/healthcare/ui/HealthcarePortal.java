package com.healthcare.ui;

import java.util.Scanner;
import com.healthcare.model.Patient;
import com.healthcare.model.Appointment;
import com.healthcare.service.PatientService;
import com.healthcare.service.AppointmentService;

public class HealthcarePortal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PatientService patientService = new PatientService();
        AppointmentService appointmentService = new AppointmentService();

        int choice;

        do {
            System.out.println("===== Healthcare Patient Portal =====");
            System.out.println("1. Add Patient");
            System.out.println("2. View All Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Book Appointment");
            System.out.println("5. View Appointments");
            System.out.println("0. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Patient ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Gender: ");
                    String gender = sc.nextLine();
                    System.out.print("Enter Disease: ");
                    String disease = sc.nextLine();

                    Patient patient = new Patient(id, name, age, gender, disease);
                    patientService.addPatient(patient);
                    break;

                case 2:
                    patientService.viewAllPatients();
                    break;

                case 3:
                    System.out.print("Enter Patient ID to Search: ");
                    int searchId = sc.nextInt();
                    Patient found = patientService.searchPatient(searchId);
                    if (found != null) {
                        found.displayPatient();
                    } else {
                        System.out.println("Patient Not Found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Appointment ID: ");
                    int appId = sc.nextInt();
                    System.out.print("Enter Patient ID: ");
                    int pId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Doctor Name: ");
                    String doctor = sc.nextLine();
                    System.out.print("Enter Date: ");
                    String date = sc.nextLine();

                    Appointment appointment = new Appointment(appId, pId, doctor, date);
                    appointmentService.bookAppointment(appointment);
                    break;

                case 5:
                    appointmentService.viewAppointments();
                    break;

                case 0:
                    System.out.println("Exiting Portal...");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 0);

        sc.close();
    }
}
