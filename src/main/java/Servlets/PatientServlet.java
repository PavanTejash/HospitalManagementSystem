package Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.PatientDAO;
import entity.Patient;

@WebServlet("/patient")
public class PatientServlet extends HttpServlet{
	
	private PatientDAO patientDAO = new PatientDAO();
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String action = req.getParameter("action");
		switch(action) {
		case "add" : addPatient(req , resp); break;
		case "update": updatePatient(req, resp); break;
		case "delete": deletePatient(req, resp); break;
		case "search": searchPatient(req, resp); break;
		case "view": viewPatients(req, resp); break;
		}
	}

	private void viewPatients(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		
		List<Patient> patients = patientDAO.getAllPatients();
		PrintWriter out = resp.getWriter();
		
		for (Patient patient : patients) {

            out.println("ID : " + patient.getPatientId());
            out.println("Name : " + patient.getName());
            out.println("Age : " + patient.getAge());
            out.println("Gender : " + patient.getGender());
            out.println("Phone : " + patient.getPhone());
            out.println("Address : " + patient.getAddress());
    
        }
		
	}

	private void searchPatient(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		
		int patientId = Integer.parseInt(req.getParameter("patientId"));

        Patient patient = patientDAO.findPatientById(patientId);

        PrintWriter out = resp.getWriter();

        if (patient != null) {

            out.println("ID : " + patient.getPatientId());
            out.println("Name : " + patient.getName());
            out.println("Age : " + patient.getAge());
            out.println("Gender : " + patient.getGender());
            out.println("Phone : " + patient.getPhone());
            out.println("Address : " + patient.getAddress());

        } else {

            out.println("Patient not found");
        }
		
	}

	private void deletePatient(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		
		int patientId = Integer.parseInt(req.getParameter("patientId"));
		patientDAO.deletePatient(patientId);
		resp.getWriter().println("Deleted sucessfully");
		
	}

	private void updatePatient(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		
		int patientId = Integer.parseInt("patientId");
		Patient patient = patientDAO.findPatientById(patientId);
		
		if(patient != null) {
			
			patient.setName(req.getParameter("name"));
            patient.setAge(Integer.parseInt(req.getParameter("age")));
            patient.setGender(req.getParameter("gender"));
            patient.setPhone(req.getParameter("phone"));
            patient.setAddress(req.getParameter("address"));
            
            patientDAO.updatePatient(patient);
            resp.getWriter().println("Updated sucessfully");
            
		}
		else {
			
			resp.getWriter().println("patient not found..");
			
		}
		
	}

	private void addPatient(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		
		Patient patient = new Patient();
		
		patient.setName(req.getParameter("name"));
        patient.setAge(Integer.parseInt(req.getParameter("age")));
        patient.setGender(req.getParameter("gender"));
        patient.setPhone(req.getParameter("phone"));
        patient.setAddress(req.getParameter("address"));
		
        patientDAO.savePatient(patient);
        resp.getWriter().println("Added sucessfully");
	}
}
