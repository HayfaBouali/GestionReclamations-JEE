package tn.essat.model;

public class Reclamation {
	private int id;
	private String sujet;
	private String contenu;
	private Produit prod;
	public Reclamation() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Reclamation(int id, String sujet, String contenu, Produit prod) {
		super();
		this.id = id;
		this.sujet = sujet;
		this.contenu = contenu;
		this.prod = prod;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getSujet() {
		return sujet;
	}
	public void setSujet(String sujet) {
		this.sujet = sujet;
	}
	public String getContenu() {
		return contenu;
	}
	public void setContenu(String contenu) {
		this.contenu = contenu;
	}
	public Produit getProd() {
		return prod;
	}
	public void setProd(Produit prod) {
		this.prod = prod;
	}

}
