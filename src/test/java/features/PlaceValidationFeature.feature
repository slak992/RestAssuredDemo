Feature: Validate Google Plcae API

@AddPlace
Scenario Outline: Verify whether user able to add place using addPlaceAPI
	Given addPlaceAPI payload with "<name>", "<address>" and "<language>" 
	When user send "addPlaceAPI" request using "post" http method
	Then "addPlaceAPI" response code should be 200
	And "addPlaceAPI" response "status" should be "OK"
	And "addPlaceAPI" response "scope" should be "APP"
	And "name" should match with "getPlaceAPI" request
	
	Examples:
	|name						|address									|language		|
	|Frontline house|29, side layout, cohen 00|French-IN	|
	|Backline house |30, side layout, cohen 00|English		|

@DeletePlace
Scenario: Verify whether user able to delete place using deletePlaceAPI
	When user send "deletePlaceAPI" request using "delete" http method
	Then "deletePlaceAPI" response code should be 200
	And "deletePlaceAPI" response "status" should be "OK"
	
	