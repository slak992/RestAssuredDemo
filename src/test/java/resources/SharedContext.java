package resources;

import java.util.ArrayList;
import java.util.List;


public class SharedContext {
	
	private static SharedContext sharedContextInstance = null;
	private List<String> placeIdList = new ArrayList<String>();
	
	private SharedContext() {}
	
	public static SharedContext getInstance()
	{
		if(sharedContextInstance==null)
		{
			sharedContextInstance = new SharedContext();
			
		}
		return sharedContextInstance;
	}

	public List<String> getPlaceId() {
		return sharedContextInstance.placeIdList;
	}

	public void setPlaceId(String placeId) {
		sharedContextInstance.placeIdList.add(placeId);
		
	}
	public void removePlaceID(String placeID)
	{
		sharedContextInstance.placeIdList.remove(placeID);
	}

	
	
	
}
