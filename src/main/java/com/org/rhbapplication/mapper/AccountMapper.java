package com.org.rhbapplication.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.org.rhbapplication.dto.AccountDto;
import com.org.rhbapplication.model.Account;

@Mapper(componentModel = "spring")
public interface AccountMapper {

	@Mapping(target = "id", ignore = true)
	Account toEntity(AccountDto accountDto);

	AccountDto fromEntity(Account account);

	@Mapping(target = "id", ignore = true)
	void updateAccountFromDto(AccountDto dto, @MappingTarget Account entity);

	default List<AccountDto> fromEntityList(List<Account> accounts) {
		if (accounts == null)
			return List.of(); // return empty list instead of null
		return accounts.stream().map(this::fromEntity).collect(Collectors.toList());
	}

}
