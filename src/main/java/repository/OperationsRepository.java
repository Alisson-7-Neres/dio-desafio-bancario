package repository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

import bank.Main;
import model.Account;
import model.Investment;
import model.Pix;
import model.Register;
import model.UserDomain;
import service.InvestimentService;

public class OperationsRepository {


    LinkedList<UserDomain> listUserDomain = new LinkedList<>();
    LinkedList<Account> listAccount = new LinkedList<>();
    LinkedList<Register> listRegister = new LinkedList<>();
    LinkedList<Pix> listPix = new LinkedList<>();
    LinkedList<Investment> listInvestment = new LinkedList<>();
    UserDomain currentUser;
    static InvestimentService investmentService = new InvestimentService();
    
	public void validate(int login, String password) throws InterruptedException {
		for (UserDomain user : listUserDomain) {
			if (user.getAccount().getNumberAccount() == login && user.getPassword().equals(password)) {
				System.out.println("Usuário logado!");
				currentUser = user;
				Thread.sleep(5000);
				Main.menu();
				return;
			}
		}
		System.err.println("Conta ou senha incorreta(s)");
		Thread.sleep(5000);
		Main.menuLogin();
	}

    public void createAccount(String name, String password) throws InterruptedException {
        Account account = new Account();
        UserDomain user = new UserDomain();
        Random random = new Random();
        
        int numberAccount = random.nextInt(500_000);
        
        account.setNumberAccount(numberAccount);
        user.setName(name);
        user.setPassword(password);
        user.setAccount(account);
        
        System.out.printf("Conta criada!\n" +
                          "[\nNúmero da conta: " + account.getNumberAccount() +
                       //   "\nChave pix: " + account.getPix().getKey() +
                          "\nSaldo: " + account.getBalance() + "]");
        listAccount.add(account);
        listUserDomain.add(user);
		currentUser = user;
        Main.menu();
    }

    public void viewBalance() throws InterruptedException {
    	System.out.println(currentUser.getAccount().toString());
    	//System.out.println("\nData da operação: " + currentUser.getAccount().getLog());
    	Main.menu();
    }

    public void deposit(BigDecimal balance) throws InterruptedException {
    	for (UserDomain user : listUserDomain) {
    		if(user.getAccount().getNumberAccount() == currentUser.getAccount().getNumberAccount()) {
    		BigDecimal newBalance = user.getAccount().getBalance().add(balance);

    		user.getAccount().setBalance(newBalance);
    		System.out.println("Depósito realizado!");
            System.out.println("Conta: " + user.getAccount().getNumberAccount());
            System.out.println("Novo saldo: " + user.getAccount().getBalance());
            break;
    		}
    	}
    		Main.menu();
    }
    public void withdraw(BigDecimal withdraw) throws InterruptedException {
    	for(UserDomain user : listUserDomain) {
    		if(user.getAccount().getNumberAccount() == currentUser.getAccount().getNumberAccount()) {
    		if(user.getAccount().getBalance().compareTo(withdraw) == 0 || (user.getAccount().getBalance().compareTo(withdraw) > 0)) {
    		BigDecimal newBalance = user.getAccount().getBalance().subtract(withdraw);
    		user.getAccount().setBalance(newBalance);
    		System.out.println("Saldo: " + user.getAccount().getBalance());
    		break;
    		} else {
        		System.err.printf("Saldo insuficiente!");
        		Thread.sleep(5000);
        	}
    	} 
    }
         Main.menu();
    }

	public void transfer(int recipient, BigDecimal value) throws InterruptedException {
		BigDecimal balance = currentUser.getAccount().getBalance();
		BigDecimal subtract = balance.subtract(value);
		currentUser.getAccount().setBalance(subtract);
		
		for (UserDomain user : listUserDomain) {
			if (user.getAccount().getNumberAccount() == recipient
					&& currentUser.getAccount().getNumberAccount() != recipient) {
				Register register = new Register();
				BigDecimal newBalance = user.getAccount().getBalance().add(value);
				user.getAccount().setBalance(newBalance);
				
				LocalDate day = LocalDate.now();
				DateTimeFormatter formatterDay = DateTimeFormatter.ofPattern("dd/MM/yy");
				String dayFormatted = day.format(formatterDay);
				
				LocalDateTime time = LocalDateTime.now();
				DateTimeFormatter formatterHour = DateTimeFormatter.ofPattern("HH:mm:ss");
				String timeFormatted = time.format(formatterHour);

				register.setDay(dayFormatted);
				register.setTime(timeFormatted);
				register.setDeposit(value);
				user.setRegister(register);
				
				listRegister.add(register);
				listUserDomain.add(user);
				
				System.out.printf("Remetente: " + currentUser.getAccount().toString() +
									"\nDestinatário: " + user.getAccount().toString() +
									"\nLog: " + user.getRegister().toString());
				break;
			}
		}
		Main.menu();
	}
	
	
	public void cadasterPix(String key) throws InterruptedException {
		Pix pix = new Pix();
		//Account account = new Account();
		UserDomain userDomain = new UserDomain();
		
		List<String> keys = new LinkedList<>();
		pix.setKey(keys);
		userDomain.setPix(pix);
		keys.add(key);
		//userDomain.setAccount(account);
		listUserDomain.add(userDomain);
		listPix.add(pix);
		currentUser.setPix(pix);
		//viewPix();
		Main.menuPix();
	}
	
	public void removePix(String remove) throws InterruptedException {
		for(Pix pix : listPix) {
			if (currentUser.getPix().getKey().toString().equalsIgnoreCase("["+remove+"]")) {
				if(currentUser.getPix().getKey().remove(remove)) {
				System.out.println("Pix removido!");
				Thread.sleep(3000);
				viewPix();
				}
			}
		}
	}
	
	public void viewPix() throws InterruptedException {
		if(listPix.isEmpty()) {
			System.err.println("Não há chave(s) pix cadastradas!");
			Thread.sleep(3000);
			Main.menuPix();
		}
		for(Pix run : listPix) {
			System.out.println(run);
		}
		Main.menuPix();
	}
	
	public void investment() {
		UserDomain userDomain = new UserDomain();
		Investment cdb = new Investment(
				1L,
				"CDB",
				new BigDecimal("1000.00"),
				new BigDecimal("0.12"), // 12% ao ano
				LocalDate.of(2025, 1, 1),
				LocalDate.of(2026, 1, 1)
				);
		userDomain.setInvestment(cdb);
		
		listInvestment.add(cdb);
		currentUser.setInvestment(cdb);
		
		//BigDecimal rendimento = investmentService.calculateExpectedReturn();
		        long days = ChronoUnit.DAYS.between(cdb.getStartDate(), cdb.getMaturityDate());
		        BigDecimal years = BigDecimal.valueOf(days).divide(BigDecimal.valueOf(365), 10, RoundingMode.HALF_UP);

		        // Fórmula de juros compostos: M = P * (1 + i)^t
		        BigDecimal total = cdb.getAmount().multiply(
		                BigDecimal.ONE.add(cdb.getAnnualRate()).pow(years.intValue()) );

		        //return total.subtract(getAmount()); // Retorna apenas o rendimento, não o total
		System.out.println(cdb);
		//System.out.println("Rendimento esperado: R$ " + cdb.rendimento);
	}
}