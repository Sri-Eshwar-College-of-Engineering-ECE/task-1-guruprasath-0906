package com.healthcare.service;

import java.util.ArrayList;
import com.healthcare.model.Appointment;

public class AppointmentService {

    private ArrayList<Appointment> appointments = new ArrayList<>();

    public void bookAppointment(Appointment appointment) {
        appointments.add(appointment);
        System.out.println("Appointment Booked Successfully!");
    }

    public void viewAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No Appointments Found.");
            return;
        }

        for (Appointment a : appointments) {
            a.displayAppointment();
        }
    }
}
