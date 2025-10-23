package com.BZGames.GonopolyMo.interfaces

import com.BZGames.GonopolyMo.enums.SpaceType
import com.BZGames.GonopolyMo.enums.TokenType

interface BoardSpace {

	//out of 40
	Long id

	String name

	Long moneyToCollect

	SpaceType spaceType

	Boolean isPlayerPresent

	Boolean areActionsComplete

	Boolean hasToken

	TokenType tokenType
}