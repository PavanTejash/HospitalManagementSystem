package Servlets;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.AppointmentDAO;
import dao.DoctorDAO;
import dao.PatientDAO;
import entity.Appointment;
import entity.Doctor;
import entity.Patient;

@WebServlet("/appointment")
public class AppointmentServlet extends HttpServlet{
	
	private AppointmentDAO appointmentDAO = new AppointmentDAO();
	private PatientDAO patientDAO = new PatientDAO();
    private DoctorDAO doctorDAO = new DoctorDAO();
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String action = req.getParameter("action");
		
		switch (action) {

        case "add": addAppointment(req, resp); break;

        case "update": updateAppointment(req, resp); break;

        case "delete": deleteAppointment(req, resp); break;

        case "search": searchAppointment(req, resp); break;

        case "view": viewAppointment(req, resp); break;

        default: resp.getWriter().println("Invalid action");
        }
 
	}

	private void viewAppointment(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		
		List<Appointment> appointments = appointmentDAO.getAllAppointments();
		
		for(Appointment appointment : appointments) {
			
			resp.getWriter().println("Appointment ID : "+ appointment.getAppointmentId());
			resp.getWriter().println("Patient Name : "+ appointment.getPatient().getName());
			resp.getWriter().println("Doctor Name : "+ appointment.getDoctor().getDoctorName());
			resp.getWriter().println("Appointment Time : "+ appointment.getAppointmentTime());
			resp.getWriter().println("Appointment Date : "+ appointment.getAppointmentDate());
			
			resp.getWriter().print("-------------------------------------------------------------");
			
		}
		
	}

	private void searchAppointment(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		
		int appointmentId = Integer.parseInt(req.getParameter("appointmentId"));
		Appointment appointment = appointmentDAO.findAppointmentById(appointmentId);
		
		if(appointment != null) {
			
			resp.getWriter().println("Appointment ID : "+ appointment.getAppointmentId());
			resp.getWriter().println("Patient Name : "+ appointment.getPatient().getName());
			resp.getWriter().println("Doctor Name : "+ appointment.getDoctor().getDoctorName());
			resp.getWriter().println("Appointment Time : "+ appointment.getAppointmentTime());
			resp.getWriter().println("Appointment Date : "+ appointment.getAppointmentDate());
			
		}
		else {
			
			resp.getWriter().println("No appointment found");
			
		}
		
	}

	private void deleteAppointment(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		
		int appointmentId = Integer.parseInt(req.getParameter("appointmentId"));
		appointmentDAO.deleteAppointment(appointmentId);
		
		resp.getWriter().println("Deleted appointment sucessfully");
		
		
	}

	private void updateAppointment(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		
		int appointmentId = Integer.parseInt(req.getParameter("appointmentId"));
		Appointment appointment = appointmentDAO.findAppointmentById(appointmentId);
		
		if(appointment != null) {
			
			int patientId = Integer.parseInt("patientId");
			Patient patient = patientDAO.findPatientById(patientId);
			
			int doctorId = Integer.parseInt(req.getParameter("doctorId"));
			Doctor doctor = doctorDAO.findDoctorById(doctorId);
			
			
			LocalDate appointmentDate = LocalDate.parse(req.getParameter("date"));
	        LocalTime appointmentTime = LocalTime.parse(req.getParameter("time"));
	        
	        appointment.setPatient(patient);
	        appointment.setDoctor(doctor);
	        appointment.setAppointmentDate(appointmentDate);
	        appointment.setAppointmentTime(appointmentTime);
	        
	        appointmentDAO.updateAppointment(appointment);
	        
	        resp.getWriter().println("Appointment updated sucessfully");
	        
		}
		else {
			
			resp.getWriter().println("No appointment found");
			
		}
		
	}

	private void addAppointment(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		
		int patientId = Integer.parseInt(req.getParameter("patientId"));
		Patient patient = patientDAO.findPatientById(patientId);
		
		int doctorId = Integer.parseInt(req.getParameter("doctorId"));
		Doctor doctor = doctorDAO.findDoctorById(doctorId);
		
		Appointment appointment = new Appointment();
		
		LocalDate appointmentDate = LocalDate.parse(req.getParameter("date"));
        LocalTime appointmentTime = LocalTime.parse(req.getParameter("time"));
		
		appointment.setPatient(patient);
		appointment.setDoctor(doctor);
		appointment.setAppointmentDate(appointmentDate);
		appointment.setAppointmentTime(appointmentTime);
		
		appointmentDAO.saveAppointment(appointment);
		
		resp.getWriter().println("Appointment booked sucessfully");
		
	}
}
