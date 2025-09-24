package tp2;

class Personne{
	private String nom,prenom,sexe;
	private int age;
	
	Personne(){
		nom="Ben ALI";
		prenom="Med";
		sexe="Masculin";
		age=30;
	}
	
	Personne(String nom,String prenom,String sexe,int age){
		this.nom=nom;
		this.prenom=prenom;
		this.sexe=sexe;
		this.age=age;
	}
	
	String getName() {
		return nom;
	}
	String getPrenom() {
		return prenom;
	}
	String getSexe() {
		return sexe;
	}
	int getAge() {
		return age;
	}
	
	void affiche(){
		System.out.println("Nom: "+this.nom+" \nPrenom: "+this.prenom+" \nsexe: "+this.sexe+" \nage: "+this.age);
	}
	boolean sameLastName(Personne p) {
		return this.nom==p.nom;
	}
	boolean PlusAgé(Personne p) {
		return this.age>age;
	}
}


public class Pers {
	public static void main(String[]args) {
		Personne p1=new Personne();
		Personne p2=new Personne("ben alaya","Arbi","Masculin",55);
		p1.affiche();
		System.out.println("\n---------------------");
		p2.affiche();
		System.out.println("\n---------------------");
		if (p1.sameLastName(p2)) {
			System.out.println("Meme nom de famille");
		}
		else{
			System.out.println("Nom de famille different");
		}
		System.out.println("\n---------------------");
		if (p1.PlusAgé(p2)) {
			System.out.println("Med est plus agé");
		}
		else{
			System.out.println("Arbi est plus agé");
		}
	}
}

