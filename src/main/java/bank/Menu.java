package bank;

import java.util.Scanner;

import javax.security.auth.login.LoginException;

import bank.exceptions.AmountException;

public class Menu {
  private Scanner scanner;

  public static void main(String[] args) {

    System.out.println("Welcome to Bank!");
    Menu menu = new Menu();
    menu.scanner = new Scanner(System.in);
    Customer customer = menu.authenticateCustomer();    
    if(customer!=null){
      Account account = DataSource.getAccount(customer.getAccountID());
      menu.showMenu(customer, account);
    }

  }

  private Customer authenticateCustomer(){
    System.out.println("Please enter your username:");
    String username = scanner.next(); 
    System.out.println("Please enter your password:");
    String password = scanner.next();
    Customer customer = null;
    try {
      customer = Authenticator.login(username, password);
    } catch (LoginException e) {
      e.printStackTrace();
    }
    return customer;
  }

  private void showMenu(Customer customer, Account account){
    int action=0;

    while (action!=4 && customer.isAuthenticated()) {
      System.out.println("=============================");
      System.out.println("Select which option you would like to perform...");
      System.out.println("1 to deposit...");
      System.out.println("2 to withdraw...");
      System.out.println("3 to check balance...");
      System.out.println("4 to exit transaction");
      System.out.println("==============================");

      action = scanner.nextInt();
      double amount=0;

      switch (action) {
        case 1:
        System.out.println("How much would you like to deposit?"); 
        amount = scanner.nextDouble(); 
          try {
            account.deposit(amount);
          } catch (AmountException e) {
            System.out.println(e.getMessage());
            System.out.println("Please try again.");
          }        
        break;
        
        case 2:
        System.out.println("How much would you like to withdraw?");
        amount = scanner.nextDouble();
        try{
          account.withdraw(amount);
        }
        catch(AmountException e ){
          System.out.println(e.getMessage());
          System.out.println("Please try again.");
        }
        break;

        case 3:
        System.out.println("Current balance is:" + account.getBalance());
        break;

        case 4:
        Authenticator.logout(customer);
        System.out.println("Thank you for using our bank.");
        default:
        System.out.println("Invalid operation. Please try again4 ");
        break;
      }

    }
  }
}
