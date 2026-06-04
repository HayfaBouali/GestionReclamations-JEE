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
import tn.essat.model.Produit;

/**
 * Servlet implementation class ListeProds
 */
@WebServlet("/ListeProds")
public class ListeProds extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ListeProds() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.setContentType("text/html");
		PrintWriter out= response.getWriter();
		IGestion dao= new GestionImp();
		List<Produit> liste= dao.getAllProduits();
		out.println("<h1>Gestion des reclamations</h1>");
		out.println("<h2>Liste des produits</h2>");
		out.println("<table border=1>");
		for(Produit p : liste) {
			out.println("<tr>");
			out.println("<td>"+p.getId()+"</td>");
			out.println("<td>"+p.getTitre()+"</td>");
			out.println("<td>"+p.getModele()+"</td>");
			out.println("<td> <a href='ListeRec?id="+p.getId()+"'>Liste des recs</a> </td>");
			out.println("</tr>");
}
			
		
		out.println("</table>");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
