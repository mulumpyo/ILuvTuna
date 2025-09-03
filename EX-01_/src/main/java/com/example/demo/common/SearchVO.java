package com.example.demo.common;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Data;

@Data
public class SearchVO {

	@JsonIgnore
	Integer first;
	
	@JsonIgnore
	Integer last;
	
}
