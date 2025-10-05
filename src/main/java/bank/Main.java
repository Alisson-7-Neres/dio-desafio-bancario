package bank;

import java.math.BigDecimal;
import java.util.InputMismatchException;
import java.util.Scanner;

import model.MenuLogin;
import model.MenuOption;
import model.MenuPix;
import model.UserDomain;
import repository.OperationsRepository;

public class Main {
	static OperationsRepository operations = new OperationsRepository();
	static UserDomain userDomain;

	public static void main(String[] args) throws InterruptedException {
		menuLogin();
		menu();
	}
	
	public static void menuLogin() throws InterruptedException {

		try {
			System.out.println("1 - Criar conta\n" + "2 - Fazer login\n" + "3 - Sair");
			@SuppressWarnings("resource")
			Scanner input = new Scanner(System.in);
			
			System.out.printf("-> ");
			int option = input.nextInt();
			MenuLogin selectedOption = MenuLogin.values()[option -1];
			switch (selectedOption) {
			case CREATEACCOUNT -> createAccount();
			case VALIDATE -> login();
			case EXIT -> System.exit(0);
			}
		} catch (InputMismatchException inputMismatchException) {
			System.err.println("Opção inválida!");
			Thread.sleep(5000);
			menuLogin();
        }
	}

	public static void menu() throws InterruptedException {
        System.out.println("\n##########MENU##########" +
        "\nSelecione a opção:");
        
        System.out.println("1 - Ver saldo\n" + 
        				   "2 - Depositar\n" + 
        				   "3 - Sacar\n" +
        				   "4 - Transferir\n" +
        				   "5 - PIX\n" +
        				   "6 - Investimento\n" +
        				   "7 - Logout");

        try {
        	@SuppressWarnings("resource")
        Scanner inputMenu = new Scanner(System.in);
        System.out.printf("-> ");
        int optionMenu = inputMenu.nextInt();
        var selectedOption = MenuOption.values()[optionMenu - 1];
        switch(selectedOption) {
            case VIEWBALANCE -> viewBalance();
            case DEPOSIT -> deposit();
            case WITHDRAW -> withdraw();
            case TRANSFER -> transfer();
            case PIX -> menuPix();
            case INVESTMENT -> investment();
            case MENULOGIN -> menuLogin();
            default -> menu();
        }
       } catch(InputMismatchException inputMismatchException) {
    	   System.err.println("Opção inválida!");
    	   Thread.sleep(5000);
    	   menu();
       }
    }
	
	public static void menuPix() throws InterruptedException {
        System.out.println("\n##########PIX##########" +
        "\nSelecione a opção:");
        
        System.out.println("1 - Cadastrar\n" + 
        				   "2 - Remover\n" + 
        				   "3 - Ver chave(s)\n" +
        				   "4 - Voltar");

        try {
        	@SuppressWarnings("resource")
        Scanner inputPix = new Scanner(System.in);
        System.out.printf("-> ");
        int optionMenu = inputPix.nextInt();
        var selectedOption = MenuPix.values()[optionMenu - 1];
        switch(selectedOption) {
            case CADASTER -> cadasterPix();
            case REMOVE -> removePix();
            case VIEWPIX -> viewPix();
            case BACK -> menu();
            default -> menu();
        }
       } catch(InputMismatchException inputMismatchException) {
    	   System.err.println("Opção inválida!");
    	   Thread.sleep(5000);
    	   menu();
       }
    }

	@SuppressWarnings("resource")
	public static void createAccount() throws InterruptedException {
		Scanner inputName = new Scanner(System.in);
		Scanner inputPassword = new Scanner(System.in);

		System.out.printf("Nome: ");
		String name = inputName.nextLine();
		System.out.printf("Senha: ");
		String password = inputPassword.nextLine();
		operations.createAccount(name, password);
	}
	
	@SuppressWarnings("resource")
	public static void login() throws InterruptedException {
		Scanner inputLogin = new Scanner(System.in);
		Scanner inputPassword = new Scanner(System.in);
		
		System.out.printf("Digite o número da conta -> ");
		int login = inputLogin.nextInt();
		System.out.printf("Digite a senha -> ");
		String password = inputPassword.nextLine();
		
		operations.validate(login,password);
		
	}

	public static void viewBalance() throws InterruptedException {
		operations.viewBalance();
	}

	@SuppressWarnings("resource")
	public static void deposit() throws InterruptedException {
		Scanner inputDeposit = new Scanner(System.in);

		System.out.printf("Valor a ser depósitado: ");
		BigDecimal deposit = inputDeposit.nextBigDecimal();
		operations.deposit(deposit);
	}
	
	@SuppressWarnings("resource")
	public static void withdraw() throws InterruptedException {
		Scanner inputAccount = new Scanner(System.in);
		System.out.printf("Qual o valor: ");
		BigDecimal amount = inputAccount.nextBigDecimal();
		operations.withdraw(amount);
	}
	
	@SuppressWarnings("resource")
	public static void transfer() throws InterruptedException {
		Scanner inputRecipient = new Scanner(System.in);
		Scanner inputValue = new Scanner(System.in);
		
		System.out.printf("Numero da conta do destinatário: ");
		int recipient = inputRecipient.nextInt();
		System.out.printf("Qual valor: ");
		BigDecimal value = inputValue.nextBigDecimal();
		
		operations.transfer(recipient, value);
	}
	
	@SuppressWarnings("resource")
	public static void cadasterPix() throws InterruptedException {
		Scanner inputCadaster = new Scanner(System.in);
		System.out.printf("Cadastrar chave pix: ");
		String pix = inputCadaster.nextLine();
		
		operations.cadasterPix(pix);
	}
	
	@SuppressWarnings("resource")
	public static void removePix() throws InterruptedException {
		Scanner inputRemove = new Scanner(System.in);
		System.out.println("Digite a chave pix que deseja remover!");
		String remove = inputRemove.nextLine();
		operations.removePix(remove);
	}
	
	public static void viewPix() throws InterruptedException {
		operations.viewPix();
	}
	
	public static void investment() {
		operations.investment();
	}
}