package com.minibayeightyeight.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseFavoriteDTO {

	private Integer ownerId;

	private Integer favoriteId;

	private Integer favoriteStatus;
	
	private Integer nextOrPrevious;
}

