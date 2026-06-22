package dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import entity.Appointment;
import utility.HibernateUtil;

public class AppointmentDAO {

//	add and saving the appointment details
	
    public void saveAppointment(Appointment appointment) {
        EntityManager em = HibernateUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();

        et.begin();
        em.persist(appointment);
        et.commit();

        em.close();
    }

//    updating the appointment details
    
    public void updateAppointment(Appointment appointment) {
        EntityManager em = HibernateUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();

        et.begin();
        em.merge(appointment);
        et.commit();

        em.close();
    }

//    deleting the appointment details
    
    public void deleteAppointment(int appointmentId) {
        EntityManager em = HibernateUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();

        Appointment appointment = em.find(Appointment.class, appointmentId);

        if (appointment != null) {
            et.begin();
            em.remove(appointment);
            et.commit();
        }

        em.close();
    }

//    finding the appointment details 
    
    public Appointment findAppointmentById(int appointmentId) {
        EntityManager em = HibernateUtil.getEntityManager();

        Appointment appointment = em.find(Appointment.class, appointmentId);

        em.close();

        return appointment;
    }

//    listing the appoinment details
    
    public List<Appointment> getAllAppointments() {
        EntityManager em = HibernateUtil.getEntityManager();

        List<Appointment> appointments = em.createQuery("from Appointment", Appointment.class).getResultList();

        em.close();

        return appointments;
    }
}