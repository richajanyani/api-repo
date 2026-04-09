package com.api.account.pojo;

public class APIAccount {

	private Integer accountId;
	private double accBal;

	public APIAccount(Integer accountId, double accBal) {
		this.accountId = accountId;
		this.accBal = accBal;
	}

	public Integer getAccountId() {
		return accountId;
	}

	public void setAccountId(Integer accountId) {
		this.accountId = accountId;
	}

	public double getAccBal() {
		return accBal;
	}

	public void setAccBal(double accBal) {
		this.accBal = accBal;
	}

	@Override
	public String toString() {
		return "Account [accountId=" + accountId + ", accBal=" + accBal + "]";
	}
}
