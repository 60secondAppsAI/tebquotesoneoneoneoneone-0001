package com.tebquotesoneoneoneoneone.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseWatchlistDTO {

	private Integer ownerId;

	private Integer watchlistId;

	private Integer watchlistStatus;
	
	private Integer nextOrPrevious;
}

