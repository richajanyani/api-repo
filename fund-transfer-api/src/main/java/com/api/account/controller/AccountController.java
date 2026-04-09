package com.api.account.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.api.account.dto.TransferRequest;
import com.api.account.pojo.APIAccount;
import com.api.account.service.AccountService;

@RestController
@RequestMapping("/accounts")
public class AccountController {

	private AccountService accountService;
	
	public AccountController(AccountService accountService) {
		this.accountService = accountService;
	}

	Logger log = LoggerFactory.getLogger(AccountController.class);

	@PostMapping("/transfer")
	public ResponseEntity<String> fundTransfer(@RequestBody TransferRequest request) {
		accountService.fundTransfer(request.fromAccount, request.toAccount, request.amount);
		return ResponseEntity.ok("Transfer Sucessful");
	}

	@GetMapping("/{id}")
	public APIAccount getAccount(@PathVariable String id) {
		APIAccount account = accountService.getAccount(id);
		return new APIAccount(account.getAccountId(), account.getAccBal());
	}
}
