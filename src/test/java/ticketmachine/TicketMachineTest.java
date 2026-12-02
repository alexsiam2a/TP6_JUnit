package ticketmachine;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TicketMachineTest {
	private static final int PRICE = 50; // Une constante

	private TicketMachine machine; // l'objet à tester

	@BeforeEach
	public void setUp() {
		machine = new TicketMachine(PRICE); // On initialise l'objet à tester
	}

	@Test
	// On vérifie que le prix affiché correspond au paramètre passé lors de
	// l'initialisation
	// S1 : le prix affiché correspond à l’initialisation.
	void priceIsCorrectlyInitialized() {
		// Paramètres : valeur attendue, valeur effective, message si erreur
		assertEquals(PRICE, machine.getPrice(), "Initialisation incorrecte du prix");
	}

	@Test
	// S2 : la balance change quand on insère de l’argent
	void insertMoneyChangesBalance() {
		// GIVEN : une machine vierge (initialisée dans @BeforeEach)
		// WHEN On insère de l'argent
		machine.insertMoney(10);
		machine.insertMoney(20);
		// THEN La balance est mise à jour, les montants sont correctement additionnés
		assertEquals(10 + 20, machine.getBalance(), "La balance n'est pas correctement mise à jour");
	}

	@Test
	// S3 : on n'imprime pas le ticket si le montant inséré est insuffisant
	void doNotPrintIfBalanceNotEnough(){
		//GIVEN : on insère un montant inférieur au prix
		machine.insertMoney(PRICE-1);
		//WHEN /THEN : l'impression doit échouer
		assertFalse(machine.printTicket(),"Le ticket ne doit pas être imprimé si le montant est insuffisant");
	}

	@Test 
	// S4 : on imprime le ticket si le montant inséré est suffisant
	void printIfEnough(){
		//GIVEN : on insère exactement le prix
		machine.insertMoney(PRICE);
		//WHEN /THEN : l'impression doit réussir
		assertTrue(machine.printTicket(),"Le ticket doit être imprimé si le montant est suffisant");
	}

	@Test
	// S5 : quand on imprime un ticket la balance est décrémentée du prix du ticket
	void printMinusPrice(){
		//GIVEN : on insère plus que le prix
		machine.insertMoney(PRICE+20);
		//WHEN : imprime le ticket
		machine.printTicket();
		//THEN : On soustrait le prix du ticket à la balance
		assertEquals(20,machine.getBalance(),"Le prix du ticket doit etre decrementee de la balance");
	}

	@Test
	// S6 : le montant collecté est mis à jour quand on imprime un ticket(pas avant)
	void updateTotal(){
		//GIVEN : on insère de l'argent 
		machine.insertMoney(PRICE+20);
		assertEquals(0,machine.getTotal(),"Le total ne doit pas encore etre mis a jour");
		//WHEN : on imprime un ticket
		machine.printTicket();
		//THEN : on vérifier que le total se met à jour
		assertEquals(PRICE,machine.getTotal(),"Le total doit etre mis a jour");
	}

	@Test
	// S7 : refund() rend correctement la monnaie
	void giveMoneyBack(){
		//GIVEN : on met de l'argent dans la machine
		machine.insertMoney(20);
		//WHEN : on demande le refund
		//THEN : on vérifie que l'argent a bien été rendu
		assertEquals(20,machine.refund() ,"L'argent n'a pas été rendu");
	}

	@Test
	// S8 : refund() remet la balance à zero
	void balanceAtZero(){
		//GIVEN : on met de l'argent dans la machine
		machine.insertMoney(30);
		//WHEN : on demande le refund
		machine.refund();
		//THEN : on vérifie que la balance a été remise a zero
		assertEquals(0,machine.getBalance(),"La balance n'a pas été remise a zero");
	}
	@Test
	
	// S9 : on ne peut pas inserer un montant négatif
	void noNegativeAmount(){
		//GIVEN : on insere un montant negatif
		// WHEN /THEN : on vérifie que la machine renvoie une erreur
		assertThrows(IllegalArgumentException.class, () -> machine.insertMoney(-10),"On ne doit pas pouvoir inserer un montant negatif");
		// la balance ne doit pas avoir été modifiée
		assertEquals(0, machine.getBalance(), "La balance ne doit pas changer après un montant refusé");
	}


}
