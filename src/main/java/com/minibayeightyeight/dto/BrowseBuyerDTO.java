package com.minibayeightyeight.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseBuyerDTO {

	private Integer ownerId;

	private Integer buyerId;

	private Integer buyerStatus;
	
	private Integer nextOrPrevious;
}

