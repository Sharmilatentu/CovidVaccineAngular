package com.capgemini.dto;

import javax.validation.constraints.NotBlank;

public class ApiError {
	@NotBlank
private String msg;

public String getMsg() {
	return msg;
}

public void setMsg(String msg) {
	this.msg = msg;
}

}
