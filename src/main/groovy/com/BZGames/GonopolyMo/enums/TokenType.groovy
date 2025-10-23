package com.BZGames.GonopolyMo.enums

enum TokenType {

	SHIELD('SHIELD'),
	CHALLENGE('CHALLENGE'),
	RENTER('RENTER')

	private final String tokenType

	TokenType(String tokenType) {
		this.tokenType = tokenType
	}
}