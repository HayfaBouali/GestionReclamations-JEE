package tn.essat.dao;

import java.util.List;

import tn.essat.model.Produit;
import tn.essat.model.Reclamation;

public interface IGestion {
	public List<Produit> getAllProduits();
	public Produit getProduitById(int id);
	public List<Reclamation> getAllReclamationByProd(int id);
	public void addReclamation(Reclamation rec);
	public void deleteReclamation(int id);

}
