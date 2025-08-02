package resources;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import utils.AddPlaceAPIResponse;

public class Test {

	public static String getValueByKey(Object classObj, String key) 
	{
		try
		{
			String methodName = "get"+key.substring(0,1).toUpperCase()+key.substring(1).toLowerCase();
			System.out.println(methodName);
			Method method = classObj.getClass().getMethod(methodName);
			Object val = method.invoke(classObj);
			return val!= null ? val.toString():null;
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			return null;
		}
		
		
		
		
	}
	public static void main(String[] args)
	{
		AddPlaceAPIResponse res = new AddPlaceAPIResponse();
		res.setId("123");
		String id = getValueByKey(res,"Id");
		System.out.println(id);
	}

}
