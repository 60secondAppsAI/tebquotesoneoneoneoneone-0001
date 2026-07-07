package com.tebquotesoneoneoneoneone.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseInvoiceDTO {

	private Integer ownerId;

	private Integer invoiceId;

	private Integer invoiceStatus;
	
	private Integer nextOrPrevious;
}

