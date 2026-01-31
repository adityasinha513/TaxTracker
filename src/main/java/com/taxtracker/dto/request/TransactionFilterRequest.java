package com.taxtracker.dto.request;

import lombok.Data;

@Data
public class TransactionFilterRequest {

    private String financialYear;
    private Integer month;
}
	
	

