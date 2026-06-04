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
 * Servlet implementation class FormAjout
 */
@WebServlet("/FormAjout")
public class FormAjout extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public FormAjout() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
		IGestion dao=new GestionImp();
		List<Produit> liste= dao.getAllProduits();
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		
		out.println("<from method='POST' action='SaveRec'>");
		out.println("<p> Sujet : <input type=' text' name='sujet'> </p>");
		out.println("<p> contenu :<input type='text' name='contenu'> </p>");
		out.println("<p> Produit <select name='prod'>");
		for(Produit p: liste) {
			out.println("<option value='"+p.getId()+"'> "+p.getTitre()+"</option>");
			
		}
			out.println("</select> </p>");
			out.println("<input type='submit'>");
			
			out.println("</form>");
			
		}
			
	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
