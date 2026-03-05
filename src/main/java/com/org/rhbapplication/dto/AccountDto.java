package com.org.rhbapplication.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AccountDto {

	private String accUserName;

	private String passportNumber;

	private String accType;

	private long accNumber;

	private String accUserMail;

	public String getAccUserName() {
		return accUserName;
	}

	public void setAccUserName(String accUserName) {
		this.accUserName = accUserName;
	}

	public String getPassportNumber() {
		return passportNumber;
	}

	public void setPassportNumber(String passportNumber) {
		this.passportNumber = passportNumber;
	}

	public String getAccType() {
		return accType;
	}

	public void setAccType(String accType) {
		this.accType = accType;
	}

	public long getAccNumber() {
		return accNumber;
	}

	public void setAccNumber(long accNumber) {
		this.accNumber = accNumber;
	}

	public String getAccUserMail() {
		return accUserMail;
	}

	public void setAccUserMail(String accUserMail) {
		this.accUserMail = accUserMail;
	}

}
