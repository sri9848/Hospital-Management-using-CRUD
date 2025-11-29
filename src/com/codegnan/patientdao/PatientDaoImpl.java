package com.codegnan.patientdao;

import java.util.ArrayList;
import java.util.List;

import com.codegnan.Exceptions.PatientNotFoundExceptions;
import com.codegnan.patient.Patient;

public class PatientDaoImpl implements PatientDao {

    List<Patient> patientList = new ArrayList<>(); // Store patient data in ArrayList in order

    @Override
    public void save(Patient patient) {
        patientList.add(patient); // Add new patient to the list
    }

    @Override
    public List<Patient> findAll() {
        return patientList; // return all patient records from hospital
    }

    @Override
    public Patient findById(int id) throws PatientNotFoundExceptions {
        for (Patient p : patientList) { // loop for searching patient in list
            if (p.getPid() == id) { // compare given id with stored patient id
                return p; // if match found return that patient object
            }
        }
        throw new PatientNotFoundExceptions("Patient with id " + id + " not found"); 
        // if not found throw custom exception
    }

    @Override
    public Patient update(Patient patient) throws PatientNotFoundExceptions {
        for (int i = 0; i < patientList.size(); i++) { // iterate over list using index
            if (patientList.get(i).getPid() == patient.getPid()) { // check existing id with updating id
                patientList.set(i, patient); // replace old patient details with new one
                return patient; // return updated patient object
            }
        }
        throw new PatientNotFoundExceptions("Patient with id " + patient.getPid() + " not found, cannot update"); 
        // id not found so update not possible
    }

    @Override
    public void deleteById(int id) throws PatientNotFoundExceptions {
        boolean found = false; // flag to track entry

        for (int i = 0; i < patientList.size(); i++) { // loop through list
            if (patientList.get(i).getPid() == id) { // check if id matches
                patientList.remove(i); // remove patient from list
                found = true; // patient found
                break; // stop loop
            }
        }

        if (!found) { // if found is false means id not available
            throw new PatientNotFoundExceptions("Patient with id " + id + " not found, cannot delete"); 
            // throw exception
        }
    }
}
