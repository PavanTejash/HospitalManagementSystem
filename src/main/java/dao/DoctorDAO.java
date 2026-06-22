package dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import entity.Doctor;
import utility.HibernateUtil;

public class DoctorDAO {
	
//	adding and saving the details of the doctor
	
	public void saveDoctor(Doctor doctor) {
		
		EntityManager em = HibernateUtil.getEntityManager();
		EntityTransaction et = em.getTransaction();
		
		et.begin();
		em.persist(doctor);
		et.commit();
		
		em.close();
		
	}
	
//	updating the details of the doctor 
	
	public void updateDoctor(Doctor doctor) {
		
		EntityManager em = HibernateUtil.getEntityManager();
		EntityTransaction et = em.getTransaction();
		
		et.begin();
		em.persist(doctor);
		et.commit();
		
		em.close();
		
	}
	
//	deleting the details of the doctor 
	
	public void deleteDoctor(int doctorId) {
		
		EntityManager em = HibernateUtil.getEntityManager();
		EntityTransaction et = em.getTransaction();
		Doctor doctor = em .find(Doctor.class, doctorId);
		
		if(doctor != null) {
			et.begin();
			em.remove(doctor);
			et.commit();
		}
		em.close();
	}
	
//	finding the doctor  details by using doctor id
	
	public Doctor findDoctorById(int doctorId) {
		
		EntityManager em = HibernateUtil.getEntityManager();
		Doctor doctor = em.find(Doctor.class, doctorId);
		
		em.close();
		
		return doctor;
		
	}
	
//	Listing the doctors details 
	
	public List<Doctor> getAllDoctors(){
		
		EntityManager em = HibernateUtil.getEntityManager();
		List<Doctor> doctor = em.createQuery("from Doctor" , Doctor.class).getResultList();
		
		em.close();
		
		return doctor;
		
	}
}
