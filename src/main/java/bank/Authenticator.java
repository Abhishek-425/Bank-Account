package bank;

import javax.security.auth.login.LoginException;

public class Authenticator {
  public static Customer login(String username, String password) throws LoginException{
    if(username==null||password==null){
      throw new LoginException("Invalid username or password.");
    }

    Customer customer = DataSource.getCustomer(username);
    
    if(customer!=null && password.equals(customer.getPassword())){
      customer.setAuthenticated(true);
      return customer;
    }
    else{
      throw new LoginException("Invalid username or password.");
    }
  }

  public static void logout(Customer customer){
    customer.setAuthenticated(false);
  }
}
