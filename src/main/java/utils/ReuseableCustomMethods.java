package utils;

import java.lang.reflect.Method;

import io.restassured.path.json.JsonPath;

public class ReuseableCustomMethods {

	public String jsonPath(String response, String key)
	{
		System.out.println(response);
		JsonPath js = new JsonPath(response);
		String val = js.get(key).toString();
		return js.get(key).toString();
	}
	public String getClassVariablesByKey(Object obj, String key)
	{
		try
		{
			String methodName = "get"+key.substring(0,1).toUpperCase()+key.substring(1).toLowerCase();
			Method method = obj.getClass().getMethod(methodName);
			Object val = method.invoke(obj);
			return val != null ? val.toString():null;
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			return null;
		}
	}
		

}
