package com.codegnan.contoller;

import java.util.List;

import com.codegnan.service.DoctorServices;
import com.codegnan.service.DoctorServicesImpl;
import com.codegnan.doctor.Doctor;
import com.codegnan.doctorException.DoctorNotFoundException;
public class DoctorContoller {

	public static void main(String[] args) {
		DoctorServices services = new DoctorServicesImpl();

        services.addDoctor(new Doctor(1, "Hari", "Cardiology", 9876543210L));
        services.addDoctor(new Doctor(2, "Sridhar", "Neurology", 9848022338L));
        services.addDoctor(new Doctor(3, "Prasad", "Dermatology", 9010234556L));
        services.addDoctor(new Doctor(4, "Akash", "Orthopedics", 9090901122L));

        System.out.println("Doctor added Successfully");
        System.out.println("All Doctors");
        System.out.println("-----------------------");

        List<Doctor> doctors = services.getAllDoctor();
        for (Doctor d : doctors) {
            System.out.println(d);
        }

        System.out.println("Fetching Doctor With ID 2");
        try {
            Doctor fetchedDoctor = services.getDoctorById(2);
            System.out.println(fetchedDoctor);
        } catch (DoctorNotFoundException e) {
            e.printStackTrace();
        }

        System.out.println("Updating Doctor with ID 3");
        try {
            Doctor updated = services.updateDoctor(new Doctor(3, "Prasad Kumar", "ENT", 9999999999L));
            System.out.println(updated);
        } catch (DoctorNotFoundException e) {
            e.printStackTrace();
        }

        System.out.println("Deleting Doctor with ID 3");
        try {
            services.deleteDoctor(3);
            System.out.println("Deleted successfully");
        } catch (DoctorNotFoundException e) {
            e.printStackTrace();
        }

        System.out.println("After all modifications Doctor list");
        System.out.println("----------------------------------");

        List<Doctor> doctorList = services.getAllDoctor();
        for (Doctor d : doctorList) {
            System.out.println(d);
        }
	}

}
