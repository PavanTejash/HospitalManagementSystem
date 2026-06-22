package Servlets;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import dao.DoctorDAO;
import entity.Doctor;

@WebServlet("/doctor")
public class DoctorServlet extends HttpServlet{
	
	private DoctorDAO doctorDAO = new DoctorDAO();
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String action = req.getParameter("action");
		switch(action) {
		
		case "add" : addDoctor(req,resp); break;
		case "delete" : deleteDoctor(req,resp); break;
		case "update" : updateDoctor(req,resp); break;
		case "search" : searchDoctor(req,resp); break;
		case "view" : viewDoctor(req,resp); break;
		
		}
	}

	private void viewDoctor(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		
		List<Doctor> doctors = doctorDAO.getAllDoctors();
		
		for(Doctor doctor : doctors) {
			
			resp.getWriter().println("Id : "+doctor.getDoctorId());
			resp.getWriter().println("Name : "+doctor.getDoctorName());
			resp.getWriter().println("Specialization : "+doctor.getDoctorSpecialization());
			resp.getWriter().println("Experience : "+doctor.getExperience());
			resp.getWriter().println("ContactNumber : "+doctor.getContactNumber());
			resp.getWriter().println("----------------------");
			
		}
	}

	private void searchDoctor(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		
		int doctorId = Integer.parseInt(req.getParameter("doctorId"));
		Doctor doctor = doctorDAO.findDoctorById(doctorId);
		
		if(doctor != null) {
			
			resp.getWriter().println("Id : "+doctor.getDoctorId());
			resp.getWriter().println("Name : "+doctor.getDoctorName());
			resp.getWriter().println("Specialization : "+doctor.getDoctorSpecialization());
			resp.getWriter().println("Experience : "+doctor.getExperience());
			resp.getWriter().println("ContactNumber : "+doctor.getContactNumber());
			
		}
		else {
			resp.getWriter().println("Doctor not found ....");
		}
	}

	private void updateDoctor(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		
		int doctorId = Integer.parseInt(req.getParameter("doctorId"));
		Doctor doctor = doctorDAO.findDoctorById(doctorId);
		
		if(doctor != null) {
			
			doctor.setDoctorName(req.getParameter("doctorName"));
			doctor.setDoctorSpecialization(req.getParameter("doctorSpecialization"));
			doctor.setExperience(req.getParameter("experience"));
			doctor.setContactNumber(req.getParameter("contactNumber"));          
            
            doctorDAO.updateDoctor(doctor);
            
            resp.getWriter().println("Updated sucessfully");
            
		}
		else {
			resp.getWriter().println("Doctor not found...");
		}
		
	}

	private void deleteDoctor(HttpServletRequest req, HttpServletResponse resp) throws IOException{
		
		int doctorId = Integer.parseInt(req.getParameter("doctorId"));
		doctorDAO.deleteDoctor(doctorId);
		resp.getWriter().println("Deleted sucessfully");
		
	}

	private void addDoctor(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		
		Doctor doctor = new Doctor();
		
		doctor.setDoctorName(req.getParameter("doctorName"));
		doctor.setDoctorSpecialization(req.getParameter("doctorSpecialization"));
		doctor.setExperience(req.getParameter("experience"));
		doctor.setContactNumber(req.getParameter("contactNumber"));
		
		doctorDAO.saveDoctor(doctor);
		resp.getWriter().println("Added sucessfully");
		
	}
}
