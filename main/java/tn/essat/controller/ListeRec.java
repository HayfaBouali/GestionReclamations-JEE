package tn.essat.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import tn.essat.dao.GestionImp;
import tn.essat.dao.IGestion;
import tn.essat.model.Reclamation;

/**
 * Servlet implementation class ListeRec
 */
@WebServlet("/ListeRec")
public class ListeRec extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ListeRec() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
		int id= Integer.parseInt(request.getParameter("id"));
		IGestion dao = new GestionImp();
		List<Reclamation> liste = dao.getAllReclamationByProd(id);
		response.setContentType("text/html");
		PrintWriter out= response.getWriter();
		out.println("<h1>Gestion des reclamations</h1>");
		out.println("<h2>Liste des reclamations</h2>");
		out.println("<table border=1>");
		for(Reclamation r:liste) {
			out.println("<tr>");
			out.println("<td>"+r.getId()+"</td>");
			out.println("<td>"+r.getSujet()+"</td>");
			out.println("<td>"+r.getContenu()+"</td>");
			out.println("</tr>");
		}
		out.println("</table>");
		out.println("<a href='FormAjout'>ajouter une reclamation</a>");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
