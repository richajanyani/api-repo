package com.api.account.service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.api.account.exception.CustomException;
import com.api.account.pojo.APIAccount;

@Service
public class AccountService {

	private final Map<String, APIAccount> accounts = new ConcurrentHashMap<String, APIAccount>();
	private static final Logger log = LoggerFactory.getLogger(AccountService.class);

	public AccountService() {
		accounts.put("A", new APIAccount(1001, 10000.0));
		accounts.put("B", new APIAccount(1002, 20000.0));
	}

	public void fundTransfer(String from, String to, double amount) {
		APIAccount source = accounts.get(from);
		APIAccount target = accounts.get(to);
		if (source == null || target == null) {
			log.error("Account not found");
			throw new CustomException(HttpStatus.BAD_REQUEST, log.getName(),"Account not found");
		}

		if (source.getAccBal() < amount) {
			log.error("Insufficient balance");
			throw new CustomException(HttpStatus.BAD_REQUEST, log.getName(), "Insufficient balance");
		}

		log.info("Before Fund Transfer: ");
		log.info(
				"Source Account ID: " + source.getAccountId() + "Source Account Balance: " + source.getAccBal());
		log.info(
				"Target Account ID: " + target.getAccountId() + "Target Account Balance: " + target.getAccBal());
		source.setAccBal(source.getAccBal() - amount);
		target.setAccBal(target.getAccBal() + amount);
		log.info("After Fund Transfer: ");
		log.info(
				"Source Account ID: " + source.getAccountId() + "Source Account Balance: " + source.getAccBal());
		log.info(
				"Target Account ID: " + target.getAccountId() + "Target Account Balance: " + target.getAccBal());
	}

	public APIAccount getAccount(String id) {
		APIAccount account = accounts.get(id);
		if (account == null) {
			log.error("Account Not Found");
			throw new CustomException(HttpStatus.BAD_REQUEST, "AccountController", "Account not found");
		}
		return accounts.get(id);
	}

}
