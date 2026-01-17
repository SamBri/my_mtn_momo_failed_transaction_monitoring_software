package com.codefilms.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import com.codefilms.entity.Transaction;
import com.codefilms.utils.LogUtil;
import com.codefilms.utils.Settings;



public class TransactionDaoImpl {
	
	
	private static Connection getConnection() throws SQLException {
		Connection conn = null;
		String connectionString = Settings.getProperty("my_mtn_momo.db.url");

		try {

			Properties connectionProps = new Properties();
			connectionProps.put("user", Settings.getProperty("my_mtn_momo.db.user"));
			connectionProps.put("password", Settings.getProperty("my_mtn_momo.db.password"));

			conn = DriverManager.getConnection(connectionString, connectionProps);

			System.out.println("Connected to database");

		} catch (Exception e) {
			
			LogUtil.logger.error("getConnectionException",e);

		}

		return conn;

	}
	
	
	public static List<Transaction> getAllTransactions() {
		
		String query = "select * FROM transactions;";
		List<Transaction> list = new ArrayList<Transaction>();
	    try (Statement stmt = getConnection().createStatement()) {
	      ResultSet rs = stmt.executeQuery(query);
	      while (rs.next()) {
	    	Integer id = rs.getInt("ID");
	        Double amount = rs.getDouble("AMOUNT");
	        String dateCreated =  rs.getString("DATE_CREATED");
	        String dateModified =  rs.getString("DATE_MODIFIED");
	        String status = rs.getString("STATUS");
	        String transactionType = rs.getString("TRANSACTION_TYPE");
	        String sender = rs.getString("SENDER");
	        String receiver = rs.getString("RECEIVER");
	        String ccy = rs.getString("CURRENCY");
	        String transactionId = rs.getString("TRANSACTION_ID");
	        String processor = rs.getString("PROCESSOR");
	        String trxCode = rs.getString("TRX_CODE");
	        String trxMsg0 = rs.getString("TRX_MESSAGE");
	        
	        Transaction transaction = new Transaction();
	        transaction.setAmount(amount);
	        transaction.setCcy(ccy);
	        transaction.setDateCreated(dateCreated);
	        transaction.setDateModified(dateModified);
	        transaction.setId(id);
	        transaction.setProcessor(processor);
	        transaction.setReceiver(receiver);
	        transaction.setSender(sender);
	        transaction.setStatus(status);
	        transaction.setTransactionId(transactionId);
	        transaction.setTransactionType(transactionType);
	        transaction.setTrxCode(trxCode);
	        transaction.setTrxMsg0(trxMsg0);
	        
	        list.add(transaction);
	        
	     
	      }
	    } catch (Exception e) {
	    	
	    	LogUtil.logger.error("getAllTransactionsException",e);
	    	
	    }
	    
	    
	    return list;
	  }
		
		
		
	
	public static void main(String... args) {
		
		System.out.println(getAllTransactions());
		
	}

		

}
