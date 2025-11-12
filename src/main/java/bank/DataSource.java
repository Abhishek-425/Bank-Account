package bank;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DataSource {
  public static Connection connect(){
    String db_file = "jdbc:sqlite:resources/bank.db";
    Connection conn = null;
    try {
      conn = DriverManager.getConnection(db_file);
      System.out.println("Connection object obtained...");
    } catch (SQLException e) {
      // TODO: handle exception
      System.err.println("Exception occurred while connecting to db" + e.getMessage());
    }
    return conn;
}

public static Customer getCustomer(String username){

  String sqlQuery = "select * from customers where username=?";
  Customer customer=null;

  try (Connection conn = connect();PreparedStatement pstmt = conn.prepareStatement(sqlQuery) ) {
    pstmt.setString(1, username);
    try (ResultSet resultSet = pstmt.executeQuery()) {
      customer = new Customer(resultSet.getInt("id"), resultSet.getString("name"), resultSet.getString("username"), resultSet.getString("password"), resultSet.getInt("account_id"));
    }
  } catch (SQLException e) {
    // TODO: handle exception
    e.printStackTrace();
  }
  return customer;
}

public static Account getAccount(int id){
  String sqlQuery = "select * from accounts where id = ?";
  Account account=null;

  try (Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(sqlQuery)) {
    pstmt.setInt(1, id);
    try(ResultSet resultSet = pstmt.executeQuery()){
      account = new Account(resultSet.getInt("id"), resultSet.getString("type"), resultSet.getDouble("balance"));
    }
  } catch (Exception e) {
    // TODO: handle exception
    e.printStackTrace();
  }
  return account;
}

public static void updateAccountBalance(int account_id, double balance){
  String sqlQuery = "Update accounts set balance =? where id=?";

  try(Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(sqlQuery)){
    pstmt.setDouble(1, balance);
    pstmt.setInt(2, account_id);
    pstmt.executeUpdate();
  }
  catch(SQLException e){
    e.printStackTrace();
  }
}
}
