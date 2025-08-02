package resources;

import java.util.ArrayList;
import java.util.List;

import pojo.Location;
import utils.AddPlaceAPI;

public class TestDataBuild {

	public static AddPlaceAPI addPlaceAPIPayload(String houseName,String address,String language)
	{
		AddPlaceAPI addPlaceAPIObj = new AddPlaceAPI();
		Location locationObj = new Location();
		locationObj.setLat(-38.383494);
		locationObj.setLng(33.427362);
		addPlaceAPIObj.setLocation(locationObj);
		addPlaceAPIObj.setAccuracy(50);
		addPlaceAPIObj.setName(houseName);
		addPlaceAPIObj.setPhone_number("(+91) 983 893 3937");
		addPlaceAPIObj.setAddress(address);
		List<String> type = new ArrayList<String>();
		type.add("shoe park");
		type.add("shop");
		addPlaceAPIObj.setTypes(type);
		addPlaceAPIObj.setWebsite("http://google.com");
		addPlaceAPIObj.setLanguage(language);
		return addPlaceAPIObj;
		
	}
	public static String deletePlaceAPI(String placeID)
	{
		return "{\r\n"
				+ "    \"place_id\":\""+placeID+"\"\r\n"
				+ "}";
	}

}
