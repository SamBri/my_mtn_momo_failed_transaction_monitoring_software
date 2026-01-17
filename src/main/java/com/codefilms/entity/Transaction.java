package com.codefilms.entity;

public class Transaction {
	
	private Integer id;

	private Double amount;

	private String dateCreated;

	private String dateModified;

	private String status;

	private String transactionType;

	private String sender;

	private String receiver;

	private String ccy;

	private String transactionId;

	private String processor;

	private String trxCode;

	private String trxMsg0;
	

	public Transaction() {
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getDateCreated() {
		return dateCreated;
	}

	public void setDateCreated(String dateCreated) {
		this.dateCreated = dateCreated;
	}

	public String getDateModified() {
		return dateModified;
	}

	public void setDateModified(String dateModified) {
		this.dateModified = dateModified;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}

	public String getSender() {
		return sender;
	}

	public void setSender(String sender) {
		this.sender = sender;
	}

	public String getReceiver() {
		return receiver;
	}

	public void setReceiver(String receiver) {
		this.receiver = receiver;
	}

	public String getCcy() {
		return ccy;
	}

	public void setCcy(String ccy) {
		this.ccy = ccy;
	}

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public String getProcessor() {
		return processor;
	}

	public void setProcessor(String processor) {
		this.processor = processor;
	}

	public String getTrxCode() {
		return trxCode;
	}

	public void setTrxCode(String trxCode) {
		this.trxCode = trxCode;
	}

	public String getTrxMsg0() {
		return trxMsg0;
	}

	public void setTrxMsg0(String trxMsg0) {
		this.trxMsg0 = trxMsg0;
	}

	@Override
	public String toString() {
		return "Transaction [id=" + id + ", amount=" + amount + ", dateCreated=" + dateCreated + ", dateModified="
				+ dateModified + ", status=" + status + ", transactionType=" + transactionType + ", sender=" + sender
				+ ", receiver=" + receiver + ", ccy=" + ccy + ", transactionId=" + transactionId + ", processor="
				+ processor + ", trxCode=" + trxCode + ", trxMsg0=" + trxMsg0 + "]";
	}


	

}
