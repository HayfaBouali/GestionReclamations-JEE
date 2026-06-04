package tn.essat.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import tn.essat.model.Produit;
import tn.essat.model.Reclamation;

public class GestionImp implements IGestion {
	Connection cnx;
	public GestionImp() {
		try {
			Class.forName("com.mysql.jdbc.Driver");
			this.cnx=DriverManager.getConnection("jdbc:mysql://localhost:3306/revtd1","root","");
			
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
	@Override
	public List<Produit> getAllProduits() {
		List<Produit> Liste=new ArrayList<>();
		try {
			PreparedStatement  pre= this.cnx.prepareStatement("select * from produit");
			ResultSet rs= pre.executeQuery();
			while (rs.next()) {
				Produit p= new Produit(rs.getInt("id"),rs.getString("titre"),rs.getString("modele"));
				Liste.add(p);
			}
					
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		// TODO Auto-generated method stub
		return Liste;
	}
	@Override
	public Produit getProduitById(int id) {
		Produit p= null;
		try {
			PreparedStatement pre = this.cnx.prepareStatement("select * from produit where id=?");
					pre.setInt(1, id);
					ResultSet rs= pre.executeQuery();
					if(rs.next()) {
						p= new Produit(rs.getInt("id"),rs.getString("titre"),rs.getString("modele"));
					}
		}
					
			
		  catch (Exception e) {
			// TODO: handle exception
		}
		
		
		// TODO Auto-generated method stub
		return p;
	}
	@Override
	public List<Reclamation> getAllReclamationByProd(int id) {
		List <Reclamation> liste =new ArrayList<>();
		try {
			PreparedStatement pre = cnx.prepareStatement("select * from Reclamation where prod_id=?");
			pre.setInt(1, id);
			ResultSet rs= pre.executeQuery();
			while(rs.next()) {
				Reclamation rec=new Reclamation(rs.getInt("id"),rs.getString("sujet"),rs.getString("contenu"),getProduitById(rs.getInt("prod_id")));
				liste.add(rec);
			}
			
			
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		// TODO Auto-generated method stub
		return liste;
	}
	@Override
	public void addReclamation(Reclamation rec) {
		try {
			PreparedStatement pre = cnx.prepareStatement("insert into reclamation values(null,?,?,?)");
			pre.setString(1, rec.getSujet());
			pre.setString(2, rec.getContenu());
			pre.setInt(3, rec.getProd().getId());
			pre.executeUpdate();
		
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		// TODO Auto-generated method stub
		
	}
	@Override
	public void deleteReclamation(int id) {
		try {
			PreparedStatement pre=this.cnx.prepareStatement("delete from reclamation where id=?");
			pre.setInt(1,id);
			pre.executeUpdate();
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		// TODO Auto-generated method stub
		
	}
	

}
