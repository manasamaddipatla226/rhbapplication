package com.org.rhbapplication.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CommonRespDTO<T> {

	private String message;
	
	private T data;

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}
	
	
}
