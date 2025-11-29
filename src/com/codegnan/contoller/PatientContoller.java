package com.codegnan.contoller;

import java.util.List;

import com.codegnan.Exceptions.PatientNotFoundExceptions;
import com.codegnan.doctor.Doctor;
import com.codegnan.doctorException.DoctorNotFoundException;
import com.codegnan.patient.Patient;
import com.codegnan.service.DoctorServices;
import com.codegnan.service.DoctorServicesImpl;
import com.codegnan.service.PatientService;
import com.codegnan.service.PatientServicesImpl;

public class PatientContoller {

	public static void main(String[] args) {
		/*PatientService services=new PatientServicesImpl();
		services.addPatient(new Patient(1,"har","fever",1234567893l));
		services.addPatient(new Patient(2,"sri","fever",741085294l));
		services.addPatient(new Patient(3,"pra","fever",90909090258l));
		services.addPatient(new Patient(4,"akhi","fever",90909090154l));
		
		System.out.println("Patient add Sussfully");
		System.out.println("All Patients");
		System.out.println("-----------------------");
		List<Patient> patients=services.getAllPatient();
		for(Patient pnt:patients) {
			System.out.println(pnt);
		}
		System.out.println("Fetching Patient With Id2");
		try {
			Patient fatchPatient=services.getPatientById(2);
		} catch (PatientNotFoundExceptions e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Update the Patient with id3");
		try {
			Patient uddated=services.updatePatient(new Patient(3,"don","hiv",5555555));
		} catch (PatientNotFoundExceptions e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			services.deletePatient(3);
		} catch (PatientNotFoundExceptions e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("After all modifiers Patient list");
		System.out.println("----------------------------------");
		List<Patient>patient=services.getAllPatient();
		for(Patient p:patient) {
			System.out.println(p);
		}*/
		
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
