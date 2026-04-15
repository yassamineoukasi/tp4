package tp;

public class TestBanque {
	public static void main(String[] args) {
		Compte[] comptes = new Compte[4];
		
		comptes[0] = new CompteCourant("cc1","yassamine" , 10000, 500);
		comptes[1] = new CompteCourant("ce1","ouissale" , 20000, 50);
		comptes[2] = new CompteCourant("cp1","anir" , 30000, 0.50);
		comptes[3] = new CompteCourant("cc2","amir" , 30000, 100);
		for (Compte c : comptes) {
			c.deposer(1000);
			c.retirer(200);
			c.afficher();
			System.out.println(" ");
		}
		System.out.println("compte epagne:");
		for (Compte c : comptes) {
			if (c instanceof CompteEpargne) {
				c.afficher();
			}
		}
		Compte c = new CompteEpargne("e2", "esseai",1000, 0.2);
		CompteCourant cc = (CompteCourant) c;
	}

}
