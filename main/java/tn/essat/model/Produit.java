package tn.essat.model;

public class Produit {
	private int id;
	private String titre;
	private String modele;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTitre() {
		return titre;
	}
	public void setTitre(String titre) {
		this.titre = titre;
	}
	public String getModele() {
		return modele;
	}
	public void setModele(String modele) {
		this.modele = modele;
	}
	public Produit(int id, String titre, String modele) {
		super();
		this.id = id;
		this.titre = titre;
		this.modele = modele;
	}
	public Produit() {
		super();
		// TODO Auto-generated constructor stub
	}
	

}
