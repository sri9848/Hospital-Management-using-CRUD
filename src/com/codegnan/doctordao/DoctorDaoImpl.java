package com.codegnan.doctordao; 
// package for DAO implementation

import java.util.ArrayList;
import java.util.List;
// collections for storing data

import com.codegnan.doctor.Doctor; 
// doctor model
import com.codegnan.doctorException.DoctorNotFoundException; 
// custom exception

public class DoctorDaoImpl implements DoctorDao { 
// implementing all methods of DoctorDao interface

    List<Doctor> doctorList = new ArrayList<>();
    // List to store doctors in memory (temporary database)

    @Override
    public void saves(Doctor doctor) {
        doctorList.add(doctor); // add doctor to list
    }

    @Override
    public List<Doctor> findAll() {
        return doctorList; // return all doctors available
    }

    @Override
    public Doctor findByIds(int id) throws DoctorNotFoundException {
        for (Doctor d : doctorList) { // loop through list
            if (d.getDid() == id) { // check doctor id
                return d; // return doctor if found
            }
        }
        throw new DoctorNotFoundException("Doctor with id " + id + " not found"); 
        // if id not matched -> throw exception
    }

    @Override
    public Doctor updates(Doctor doctor) throws DoctorNotFoundException {
        for (int i = 0; i < doctorList.size(); i++) { // iterate using index
            if (doctorList.get(i).getDid() == doctor.getDid()) { 
                doctorList.set(i, doctor); // update doctor record
                return doctor; // return updated doctor
            }
        }
        throw new DoctorNotFoundException("Doctor with id " + doctor.getDid() + " not found, cannot update");
        // ID missing -> update not possible
    }

    @Override
    public void deleteByIds(int id) throws DoctorNotFoundException {
        boolean found = false; // flag to track delete operation success

        for (int i = 0; i < doctorList.size(); i++) { 
            if (doctorList.get(i).getDid() == id) { 
                doctorList.remove(i); // delete doctor
                found = true;
                break; // exit loop
            }
        }

        if (!found) { // if delete not done, throw exception
            throw new DoctorNotFoundException("Doctor with id " + id + " not found, cannot delete");
        }
    }
}
