package com.BZGames.GonopolyMo.enums

enum SpaceType {

	CORNER('CORNER'),
	PROPERTY('PROPERTY'),
	COMMUNITY_CHEST('COMMUNITY_CHEST'),
	TAX('TAX'),
	CHANCE('CHANCE'),
	UTILITY('UTILITY')

	SpaceType(String type) {
		this.type = type
	}

	final private String type
}