package com.BZGames.GonopolyMo.interfaces

import com.BZGames.GonopolyMo.enums.PropertyColor

interface PropertySpace {

	PropertyColor propertyColor

	Boolean hasHouses

	Integer numberOfHouses

	Boolean isHotelPresent

	Long rent

	Long rentOneHouse

	Long rentTwoHouses

	Long rentThreeHouses

	Long rentFourHouses

	Long rentHotel
}