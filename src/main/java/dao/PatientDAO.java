package dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import entity.Patient;
import utility.HibernateUtil;

public class PatientDAO {
	
//	add and saving the patient details
	
	public void savePatient(Patient patient) {
		
		EntityManager em = HibernateUtil.getEntityManager();
		EntityTransaction et = em.getTransaction();
		
		et.begin();
		em.persist(patient);
		et.commit();
		
		em.close();
		
	}
	
//	updating the patient deatails
	
	public void updatePatient(Patient patient) {
		
		EntityManager em = HibernateUtil.getEntityManager();
		EntityTransaction et = em.getTransaction();
		
		et.begin();
		em.merge(patient);
		et.commit();
		
		em.close();
		
	}
	
//	finding the pateint deatails by id 
	
	public Patient findPatientById(int patientId) {
		
		EntityManager em = HibernateUtil.getEntityManager();
		Patient patient = em.find(Patient.class, patientId);
		
		em.close();
		
		return patient;
		
	}
	
//	delete the patient details
	
	public void deletePatient(int patientId) {
		
		EntityManager em = HibernateUtil.getEntityManager();
		EntityTransaction et = em.getTransaction();
		Patient patient = em.find(Patient.class, patientId);
		
		if(patient != null) {
			et.begin();
			em.remove(patient);
			et.commit();
		}
		em.close();
	}
	
//	view all the patient Details
	
	public List<Patient> getAllPatients(){
		
		EntityManager em = HibernateUtil.getEntityManager();
		List<Patient> patient = em.createQuery("from Patient", Patient.class).getResultList();
		
		em.close();
		
		return patient;
		
	}
}
