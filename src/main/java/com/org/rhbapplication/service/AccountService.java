package com.org.rhbapplication.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.org.rhbapplication.dto.AccountDto;
import com.org.rhbapplication.dto.CommonRespDTO;
import com.org.rhbapplication.mapper.AccountMapper;
import com.org.rhbapplication.model.Account;
import com.org.rhbapplication.repository.AccountRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class AccountService {

	@Autowired
	private AccountRepository accountRepository;

	@Autowired
	private AccountMapper accountMapper;

	public CommonRespDTO<AccountDto> createUserAccount(AccountDto accountDto) {
		CommonRespDTO<AccountDto> mainResp = new CommonRespDTO<>();

		Account account = accountRepository.findByAccNumber(accountDto.getAccNumber());

		if (account != null) {
			mainResp.setMessage("Account already exist with account number");
			mainResp.setData(null);
			return mainResp;
		}
		Account accountdao = accountMapper.toEntity(accountDto);
		accountRepository.save(accountdao);
		mainResp.setMessage("Success");
		mainResp.setData(accountDto);
		return mainResp;
	}

	public CommonRespDTO<List<AccountDto>> getAllUserAccount(int pageno, int pagesize) {
		PageRequest pageRequest = PageRequest.of(pageno, pagesize);
		CommonRespDTO<List<AccountDto>> mainResp = new CommonRespDTO<>();

		Page<Account> accounts = accountRepository.findAll(pageRequest);
		List<AccountDto> dtos = accountMapper.fromEntityList(accounts.getContent());
		mainResp.setMessage("Success");
		mainResp.setData(dtos);
		return mainResp;
	}

	public CommonRespDTO<AccountDto> getUserAccountByAccNumber(Long accNumber) {
		CommonRespDTO<AccountDto> mainResp = new CommonRespDTO<>();

		Account account = accountRepository.findByAccNumber(accNumber);
		AccountDto accountdto = accountMapper.fromEntity(account);
		mainResp.setMessage("Success");
		mainResp.setData(accountdto);
		return mainResp;
	}

	public CommonRespDTO<AccountDto> updateUserAccountByAccno(Long accNumber, AccountDto accountDto) {
		CommonRespDTO<AccountDto> mainResp = new CommonRespDTO<>();

		Account account = accountRepository.findByAccNumber(accNumber);
		if (account == null) {
			mainResp.setMessage("Account does not exist with account number");
			mainResp.setData(null);
			return mainResp;
		}
		accountMapper.updateAccountFromDto(accountDto, account);
		account.setAccNumber(accNumber);
		accountRepository.save(account);

		mainResp.setMessage("Success");
		mainResp.setData(accountDto);
		return mainResp;
	}

	public CommonRespDTO<AccountDto> deleteUserAccountByAccno(Long accNumber) {
		CommonRespDTO<AccountDto> mainResp = new CommonRespDTO<>();

		accountRepository.deleteByAccNumber(accNumber);

		mainResp.setMessage("Success");
		mainResp.setData(null);
		return mainResp;
	}

}
