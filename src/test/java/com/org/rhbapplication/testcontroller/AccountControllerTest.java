package com.org.rhbapplication.testcontroller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import com.org.rhbapplication.controller.AccountController;
import com.org.rhbapplication.dto.AccountDto;
import com.org.rhbapplication.dto.CommonRespDTO;
import com.org.rhbapplication.model.Account;
import com.org.rhbapplication.service.AccountService;

@SpringBootTest
public class AccountControllerTest {

	@InjectMocks
	private AccountController accountController;

	@Mock
	private AccountService accountService;

	@Test
	void testCreateUserAccount() {

		AccountDto accountDto = new AccountDto();
		accountDto.setAccUserName("John");
		accountDto.setAccUserMail("john@example.com");

		Account account = new Account();
		account.setAccUserName("John");
		account.setAccUserMail("john@example.com");

		CommonRespDTO<AccountDto> resp = new CommonRespDTO<>();
		resp.setMessage("Success");
		resp.setData(accountDto);

		when(accountService.createUserAccount(accountDto)).thenReturn(resp);
		CommonRespDTO<AccountDto> result = accountController.createUserAccount(accountDto);

		assertThat(result).isNotNull();
	}
}
