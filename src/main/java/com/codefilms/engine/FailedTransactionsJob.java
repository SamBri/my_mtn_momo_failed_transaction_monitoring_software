package com.codefilms.engine;

import static com.codefilms.dao.TransactionDaoImpl.getAllTransactions;

import java.util.List;
import java.util.UUID;

import org.quartz.JobExecutionContext;
import org.springframework.scheduling.quartz.QuartzJobBean;

import com.codefilms.entity.Transaction;
import com.codefilms.notification.DataPayload;
import com.codefilms.notification.impl.EmailNotificationService;
import com.codefilms.notification.impl.SlackNotificationService;
import com.codefilms.utils.AsyncFailedTransactionsClient;
import com.codefilms.utils.LogUtil;

public class FailedTransactionsJob extends QuartzJobBean {

	private final SlackNotificationService slackChannel = new SlackNotificationService();
	private final EmailNotificationService emailChannel = new EmailNotificationService();

	enum FailuresType {
		Timeout, Insufficient_funds, Network_error, Switch_error, Duplicate, reversal_issues, INTERNAL_PROCESSING_ERROR,
		SERVICE_UNAVAILABLE
	}

	@Override
	protected void executeInternal(JobExecutionContext context) {

		try {

			// Detect, classify, and alert on failed transactions within minutes, not hours.
			LogUtil.logger.info("Ingest transaction events from: DB Polling");

			List<Transaction> records = getAllTransactions();

			records.forEach((txn) -> {

				switch (txn.getStatus()) {
				case "FAILED":

					DataPayload dataPayload = new DataPayload();
					String message = null;
					
					LogUtil.logger.info("Classify failures:");

					// what type of transaction
					if (txn.getTransactionType().equals("ON-US")) {

						// what was the reason
						if (txn.getTrxMsg0().contains(FailuresType.Duplicate.toString())) {

							// alert support team
							message = "trxnId {}".replace("{}", txn.getTransactionId())+" - transaction failed - " + txn.getTrxMsg0() +" - "+ "sender - "+ txn.getSender() + "receiver -" + txn.getReceiver();
							dataPayload.setText(message);
							dataPayload.setEmail_body(message);
							dataPayload.setToEmail("lunarhive@gmail.com");

							slackChannel.send(dataPayload);
							emailChannel.send(dataPayload);
							
							
							// messaging...
							//1. Take the datapayload.
							//2. post the payload to an endpoint.
							//3. web gui displays results every 5 seconds. 
							// publishing transactions message over webhook - causing tight coupling for among same parameterized applications.
							AsyncFailedTransactionsClient.pushTransactions(dataPayload);
							

						} else if (txn.getTrxMsg0().contains(FailuresType.Insufficient_funds.toString())) {

							// alert support team
							message = "trxnId {}".replace("{}", txn.getTransactionId())+" - transaction failed - " + txn.getTrxMsg0() +" - "+ "sender - "+ txn.getSender() + "receiver -" + txn.getReceiver();
							dataPayload.setText(message);
							dataPayload.setEmail_body(message);
							dataPayload.setToEmail("lunarhive@gmail.com");

							slackChannel.send(dataPayload);
							emailChannel.send(dataPayload);
							
							// messaging...
							//1. Take the datapayload.
							//2. post the payload to an endpoint.
							AsyncFailedTransactionsClient.pushTransactions(dataPayload);
					

						} else if (txn.getTrxMsg0().contains(FailuresType.Network_error.toString())) {

							// alert support team
							message = "trxnId {}".replace("{}", txn.getTransactionId())+" - transaction failed - " + txn.getTrxMsg0() +" - "+ "sender - "+ txn.getSender() + "receiver -" + txn.getReceiver();
							dataPayload.setText(message);
							dataPayload.setEmail_body(message);
							dataPayload.setToEmail("lunarhive@gmail.com");

							slackChannel.send(dataPayload);
							emailChannel.send(dataPayload);
							
							// messaging...
							//1. Take the datapayload.
							//2. post the payload to an endpoint.
							AsyncFailedTransactionsClient.pushTransactions(dataPayload);
					

						} else if (txn.getTrxMsg0().contains(FailuresType.reversal_issues.toString())) {

							// alert support team
							message = "trxnId {}".replace("{}", txn.getTransactionId())+" - transaction failed - " + txn.getTrxMsg0() +" - "+ "sender - "+ txn.getSender() + "receiver -" + txn.getReceiver();
							dataPayload.setText(message);
							dataPayload.setEmail_body(message);
							dataPayload.setToEmail("lunarhive@gmail.com");

							slackChannel.send(dataPayload);
							emailChannel.send(dataPayload);

							// messaging...
							//1. Take the datapayload.
							//2. post the payload to an endpoint.
							AsyncFailedTransactionsClient.pushTransactions(dataPayload);
					
						} else if (txn.getTrxMsg0().contains(FailuresType.Switch_error.toString())) {

							// alert support team
							message = "trxnId {}".replace("{}", txn.getTransactionId())+" - transaction failed - " + txn.getTrxMsg0() +" - "+ "sender - "+ txn.getSender() + "receiver -" + txn.getReceiver();
							dataPayload.setText(message);
							dataPayload.setEmail_body(message);
							dataPayload.setToEmail("lunarhive@gmail.com");

							slackChannel.send(dataPayload);
							emailChannel.send(dataPayload);
							
							// messaging...
							//1. Take the datapayload.
							//2. post the payload to an endpoint.
							AsyncFailedTransactionsClient.pushTransactions(dataPayload);
					

						} else if (txn.getTrxMsg0().contains(FailuresType.Timeout.toString())) {

							// alert support team
							message = "trxnId {}".replace("{}", txn.getTransactionId())+" - transaction failed - " + txn.getTrxMsg0() +" - "+ "sender - "+ txn.getSender() + "receiver -" + txn.getReceiver();
							dataPayload.setText(message);
							dataPayload.setEmail_body(message);
							dataPayload.setToEmail("lunarhive@gmail.com");

							slackChannel.send(dataPayload);
							emailChannel.send(dataPayload);
							
							// messaging...
							//1. Take the datapayload.
							//2. post the payload to an endpoint.
							AsyncFailedTransactionsClient.pushTransactions(dataPayload);
					

						}
						 else if (txn.getTrxMsg0().contains(FailuresType.INTERNAL_PROCESSING_ERROR.toString())) {

								// alert support team
								message = "trxnId {}".replace("{}", txn.getTransactionId())+" - transaction failed - " + txn.getTrxMsg0() +" - "+ "sender - "+ txn.getSender() + "receiver -" + txn.getReceiver();
								dataPayload.setText(message);
								dataPayload.setEmail_body(message);
								dataPayload.setToEmail("lunarhive@gmail.com");

								slackChannel.send(dataPayload);
								emailChannel.send(dataPayload);
								
								// messaging...
								//1. Take the datapayload.
								//2. post the payload to an endpoint.
								AsyncFailedTransactionsClient.pushTransactions(dataPayload);
						

							}		
						 else if (txn.getTrxMsg0().contains(FailuresType.SERVICE_UNAVAILABLE.toString())) {

								// alert support team
								message = "trxnId {}".replace("{}", txn.getTransactionId())+" - transaction failed - " + txn.getTrxMsg0() +" - "+ "sender - "+ txn.getSender() + "receiver -" + txn.getReceiver();
								dataPayload.setText(message);
								dataPayload.setEmail_body(message);
								dataPayload.setToEmail("lunarhive@gmail.com");

								slackChannel.send(dataPayload);
								emailChannel.send(dataPayload);
								
								// messaging...
								//1. Take the datapayload.
								//2. post the payload to an endpoint.
								AsyncFailedTransactionsClient.pushTransactions(dataPayload);
						

							}	
						
						else {

							System.out.println("Not listed.");
						}
					}

					if (txn.getTransactionType().equals("OFF-US")) {

						// what was the reason
						if (txn.getTrxMsg0().contains(FailuresType.Duplicate.toString())) {

							// alert support team
							message = "trxnId {}".replace("{}", txn.getTransactionId())+" - transaction failed - " + txn.getTrxMsg0() +" - "+ "sender - "+ txn.getSender() + "receiver -" + txn.getReceiver();
							dataPayload.setText(message);
							dataPayload.setEmail_body(message);
							dataPayload.setToEmail("lunarhive@gmail.com");

							slackChannel.send(dataPayload);
							emailChannel.send(dataPayload);
							
							
							// messaging...
							//1. Take the datapayload.
							//2. post the payload to an endpoint.
							AsyncFailedTransactionsClient.pushTransactions(dataPayload);
					

						} else if (txn.getTrxMsg0().contains(FailuresType.Insufficient_funds.toString())) {

							// alert support team
							message = "trxnId {}".replace("{}", txn.getTransactionId())+" - transaction failed - " + txn.getTrxMsg0() +" - "+ "sender - "+ txn.getSender() + "receiver -" + txn.getReceiver();
							dataPayload.setText(message);
							dataPayload.setEmail_body(message);
							dataPayload.setToEmail("lunarhive@gmail.com");

							slackChannel.send(dataPayload);
							emailChannel.send(dataPayload);
							
							
							// messaging...
							//1. Take the datapayload.
							//2. post the payload to an endpoint.
							AsyncFailedTransactionsClient.pushTransactions(dataPayload);
					

						} else if (txn.getTrxMsg0().contains(FailuresType.Network_error.toString())) {

							// alert support team
							message = "trxnId {}".replace("{}", txn.getTransactionId())+" - transaction failed - " + txn.getTrxMsg0() +" - "+ "sender - "+ txn.getSender() + "receiver -" + txn.getReceiver();
							dataPayload.setText(message);
							dataPayload.setEmail_body(message);
							dataPayload.setToEmail("lunarhive@gmail.com");

							slackChannel.send(dataPayload);
							emailChannel.send(dataPayload);
							
							
							// messaging...
							//1. Take the datapayload.
							//2. post the payload to an endpoint.
							AsyncFailedTransactionsClient.pushTransactions(dataPayload);
					

						} else if (txn.getTrxMsg0().contains(FailuresType.reversal_issues.toString())) {

							// alert support team
							message = "trxnId {}".replace("{}", txn.getTransactionId())+" - transaction failed - " + txn.getTrxMsg0() +" - "+ "sender - "+ txn.getSender() + "receiver -" + txn.getReceiver();
							dataPayload.setText(message);
							dataPayload.setEmail_body(message);
							dataPayload.setToEmail("lunarhive@gmail.com");

							slackChannel.send(dataPayload);
							emailChannel.send(dataPayload);
							
							
							// messaging...
							//1. Take the datapayload.
							//2. post the payload to an endpoint.
							AsyncFailedTransactionsClient.pushTransactions(dataPayload);
					

						} else if (txn.getTrxMsg0().contains(FailuresType.Switch_error.toString())) {

							// alert support team
							message = "trxnId {}".replace("{}", txn.getTransactionId())+" - transaction failed - " + txn.getTrxMsg0() +" - "+ "sender - "+ txn.getSender() + "receiver -" + txn.getReceiver();
							dataPayload.setText(message);
							dataPayload.setEmail_body(message);
							dataPayload.setToEmail("lunarhive@gmail.com");

							slackChannel.send(dataPayload);
							emailChannel.send(dataPayload);
							
							
							// messaging...
							//1. Take the datapayload.
							//2. post the payload to an endpoint.
							AsyncFailedTransactionsClient.pushTransactions(dataPayload);
					

						} else if (txn.getTrxMsg0().contains(FailuresType.Timeout.toString())) {

							// alert support team
							message = "trxnId {}".replace("{}", txn.getTransactionId())+" - transaction failed - " + txn.getTrxMsg0() +" - "+ "sender - "+ txn.getSender() + "receiver -" + txn.getReceiver();
							dataPayload.setText(message);
							dataPayload.setEmail_body(message);
							dataPayload.setToEmail("lunarhive@gmail.com");

							slackChannel.send(dataPayload);
							emailChannel.send(dataPayload);
							
							
							// messaging...
							//1. Take the datapayload.
							//2. post the payload to an endpoint.
							AsyncFailedTransactionsClient.pushTransactions(dataPayload);
					

						} else if (txn.getTrxMsg0().contains(FailuresType.INTERNAL_PROCESSING_ERROR.toString())) {

							// alert support team
							message = "trxnId {}".replace("{}", txn.getTransactionId())+" - transaction failed - " + txn.getTrxMsg0() +" - "+ "sender - "+ txn.getSender() + "receiver -" + txn.getReceiver();
							dataPayload.setText(message);
							dataPayload.setEmail_body(message);
							dataPayload.setToEmail("lunarhive@gmail.com");

							slackChannel.send(dataPayload);
							emailChannel.send(dataPayload);
							
							
							// messaging...
							//1. Take the datapayload.
							//2. post the payload to an endpoint.
							AsyncFailedTransactionsClient.pushTransactions(dataPayload);
					

						}
						 else if (txn.getTrxMsg0().contains(FailuresType.SERVICE_UNAVAILABLE.toString())) {

								// alert support team
								message = "trxnId {}".replace("{}", txn.getTransactionId())+" - transaction failed - " + txn.getTrxMsg0() +" - "+ "sender - "+ txn.getSender() + "receiver -" + txn.getReceiver();
								dataPayload.setText(message);
								dataPayload.setEmail_body(message);
								dataPayload.setToEmail("lunarhive@gmail.com");

								slackChannel.send(dataPayload);
								emailChannel.send(dataPayload);
								
								
								// messaging...
								//1. Take the datapayload.
								//2. post the payload to an endpoint.
								AsyncFailedTransactionsClient.pushTransactions(dataPayload);
						

							}
						
						else {

							System.out.println("Not listed.");
						}

					}

				default:

				}

			});

			/*
			 * Classify failures: Timeout Insufficient funds Network error Switch error
			 * Duplicate / reversal issues
			 */



		} catch (Exception e) {

			LogUtil.logger.error("FailedTransactionsJobException ", e);

		}

	}

}
