package com.minibayeightyeight.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseWatchListDTO {

	private Integer ownerId;

	private Integer watchListId;

	private Integer watchListStatus;
	
	private Integer nextOrPrevious;
}

