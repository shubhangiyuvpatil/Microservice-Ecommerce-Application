package com.ecommerce.userservice.entity;

public class Payment {

	   private String id;
	    private Double amount;
	    private String currency;
	    private String paymentMethod;
	    private String date;
	    private String customerId;
	    private String transactionId;
	    private String status;
		public Payment() {
			super();
			// TODO Auto-generated constructor stub
		}
		public Payment(String id, Double amount, String currency, String paymentMethod, String date, String customerId,
				String transactionId, String status) {
			super();
			this.id = id;
			this.amount = amount;
			this.currency = currency;
			this.paymentMethod = paymentMethod;
			this.date = date;
			this.customerId = customerId;
			this.transactionId = transactionId;
			this.status = status;
		}
		public String getId() {
			return id;
		}
		public void setId(String id) {
			this.id = id;
		}
		public Double getAmount() {
			return amount;
		}
		public void setAmount(Double amount) {
			this.amount = amount;
		}
		public String getCurrency() {
			return currency;
		}
		public void setCurrency(String currency) {
			this.currency = currency;
		}
		public String getPaymentMethod() {
			return paymentMethod;
		}
		public void setPaymentMethod(String paymentMethod) {
			this.paymentMethod = paymentMethod;
		}
		public String getDate() {
			return date;
		}
		public void setDate(String date) {
			this.date = date;
		}
		public String getCustomerId() {
			return customerId;
		}
		public void setCustomerId(String customerId) {
			this.customerId = customerId;
		}
		public String getTransactionId() {
			return transactionId;
		}
		public void setTransactionId(String transactionId) {
			this.transactionId = transactionId;
		}
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
	    
	    
}
