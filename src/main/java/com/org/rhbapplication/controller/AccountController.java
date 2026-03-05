package com.org.rhbapplication.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.org.rhbapplication.dto.AccountDto;
import com.org.rhbapplication.dto.CommonRespDTO;
import com.org.rhbapplication.service.AccountService;
import com.org.rhbapplication.service.ExternalApiService;

@RestController
@RequestMapping("/api")
public class AccountController {

	@Autowired
	private AccountService accountService;
	
	@Autowired
	private ExternalApiService externalApiService;

	@PostMapping("/create-user-account")
	public CommonRespDTO<AccountDto> createUserAccount(@RequestBody AccountDto accountDto) {
		return accountService.createUserAccount(accountDto);
	}

	@GetMapping("/get-all-user-account")
	public CommonRespDTO<List<AccountDto>> getAllUserAccount(@RequestParam(defaultValue = "0") int pageno,
			@RequestParam(defaultValue = "10") int pagesize) {
		return accountService.getAllUserAccount(pageno, pagesize);
	}

	@GetMapping("/get-user-account-by-accno")
	public CommonRespDTO<AccountDto> getUserAccountByAccNumber(@RequestParam Long accNumber) {
		return accountService.getUserAccountByAccNumber(accNumber);
	}

	@PutMapping("/update-user-account-by-accno/{accNumber}")
	public CommonRespDTO<AccountDto> updateUserAccountByAccno(@PathVariable Long accNumber,
			@RequestBody AccountDto accountDto) {
		return accountService.updateUserAccountByAccno(accNumber, accountDto);
	}

	@DeleteMapping("/delete-user-account-by-accno/{accNumber}")
	public CommonRespDTO<AccountDto> deleteUserAccountByAccno(@PathVariable Long accNumber) {
		return accountService.deleteUserAccountByAccno(accNumber);
	}

}
