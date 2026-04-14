package com.example.yinzcamtest.model

import com.google.gson.annotations.SerializedName

data class Response(
    @SerializedName("Team") val team: Team,
    @SerializedName("DefaultGameId") val defaultGameId: Long,
    @SerializedName("GameSection") val gameSectionInfo: List<GameSectionInfo>,
    @SerializedName("Filters") val filters: List<Filter>,
    @SerializedName("YinzNode") val yinzNode: YinzNode
)

data class Team(
    @SerializedName("TriCode") val triCode: String,
    @SerializedName("FullName") val fullName: String,
    @SerializedName("Name") val name: String,
    @SerializedName("City") val city: String,
    @SerializedName("Record") val record: String,
    @SerializedName("Wins") val wins: String,
    @SerializedName("Losses") val losses: String,
    @SerializedName("WinPercentage") val winPercentage: String,
    @SerializedName("PrimaryColor") val primaryColor: String
)

data class GameSectionInfo(
    @SerializedName("Heading") val heading: String,
    @SerializedName("Game") val gameList: List<Game>
)

data class Game(
    @SerializedName("Week") val week: String,
    @SerializedName("Label") val label: String,
    @SerializedName("TV") val tv: String,
    @SerializedName("Radio") val radio: String,
    @SerializedName("Venue") val venue: String,
    @SerializedName("WLT") val wlt: String,
    @SerializedName("GameState") val gameState: String,
    @SerializedName("Clock") val clock: String,
    @SerializedName("QuarterShorthand") val quarterShorthand: String,
    @SerializedName("Quarter") val quarter: String,
    @SerializedName("AwayScore") val awayScore: String,
    @SerializedName("HomeScore") val homeScore: String,
    @SerializedName("Down") val down: String,
    @SerializedName("IsHome") val isHome: Boolean,
    @SerializedName("ScheduleHeader") val scheduleHeader: String,
    @SerializedName("IsSuperStadium") val isSuperStadium: Boolean,
    @SerializedName("CardData") val cardData: CardData,
    @SerializedName("Id") val id: Long,
    @SerializedName("Type") val type: String,
    @SerializedName("Date") val date: Date,
    @SerializedName("Opponent") val opponent: Team,
    @SerializedName("Tickets") val tickets: Tickets,
    @SerializedName("Result") val result: String,
    @SerializedName("Home") val home: Boolean,
    @SerializedName("Buttons") val buttons: List<Button>,
    @SerializedName("SecondaryButtons") val secondaryButtons: List<Button>
)

data class CardData(
    @SerializedName("ClickThroughURL") val clickThroughURL: String,
    @SerializedName("IsDefault") val isDefault: Boolean
)

data class Date(
    @SerializedName("Numeric") val numeric: String,
    @SerializedName("Text") val text: String,
    @SerializedName("Time") val time: String,
    @SerializedName("Timestamp") val timeStamp: String,
    @SerializedName("IsTBA") val isTBA: String,
    @SerializedName("IsTba") val isTba: String
)

data class Tickets(
    @SerializedName("HasLink") val hasLink: Boolean,
    @SerializedName("Label") val label: String,
    @SerializedName("Link") val link: String
)

data class Button(
    @SerializedName("Title") val title: String,
    @SerializedName("URL") val url: String
)

data class Filter(
    @SerializedName("Name") val name: String,
    @SerializedName("QueryParameter") val queryParameter: String,
    @SerializedName("Placeholder") val placeholder: String,
    @SerializedName("Type") val type: String,
    @SerializedName("Current") val current: String,
    @SerializedName("Items") val filterItems: List<FilterItem>
)

data class FilterItem(
    @SerializedName("Id") val id: String,
    @SerializedName("Name") val name: String
)

data class YinzNode(
    @SerializedName("InVenue") val inVenue: Boolean,
    @SerializedName("VenueStatus") val venueStatus: String,
    @SerializedName("Carrier") val carrier: String,
    @SerializedName("Ads") val ads: String,
    @SerializedName("Generated") val generated: String
)
