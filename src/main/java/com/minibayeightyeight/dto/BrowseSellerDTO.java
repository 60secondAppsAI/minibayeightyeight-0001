package com.minibayeightyeight.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseSellerDTO {

	private Integer ownerId;

	private Integer sellerId;

	private Integer sellerStatus;
	
	private Integer nextOrPrevious;
}

