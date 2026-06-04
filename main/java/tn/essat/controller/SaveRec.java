package tn.essat.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import tn.essat.dao.GestionImp;
import tn.essat.dao.IGestion;
import tn.essat.model.Reclamation;

/**
 * Servlet implementation class SaveRec
 */
@WebServlet("/SaveRec")
public class SaveRec extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SaveRec() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
	}
	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String sujet = request.getParameter("sujet");
		String contenu = request.getParameter("contenu");
		int prod=Integer.parseInt( request.getParameter("prod"));
		IGestion dao=new GestionImp();
		Reclamation rec= new Reclamation();
		rec.setSujet(sujet);
		rec.setContenu(contenu);
		rec.setProd( dao.getProduitById(prod));
		dao.addReclamation(rec);
		
		response.sendRedirect("ListeRec?id="+prod);
	}

}
