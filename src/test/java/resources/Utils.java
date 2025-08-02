package resources;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class Utils {
	static RequestSpecification req;
	ResponseSpecification res;
	PrintStream log;

	public RequestSpecification requestSpecification() throws IOException
	{
		if(req==null)
		{
			log = new PrintStream(new FileOutputStream("Logging.txt"));
			req = new RequestSpecBuilder().setBaseUri(Utils.getConfigParams("baseUrl")).addQueryParam("key", Utils.getConfigParams("key"))
					.addFilter(RequestLoggingFilter.logRequestTo(log))
					.addFilter(ResponseLoggingFilter.logResponseTo(log))
					.setContentType(ContentType.JSON).build();
			return req;
		}
		return req;
		

	}
	
	public ResponseSpecification responseSpecification(int expectedResponseCode)
	{
		res = new ResponseSpecBuilder().expectStatusCode(expectedResponseCode).expectContentType(ContentType.JSON).build();
		return res;
	}
	
	public static String getConfigParams(String key) throws IOException
	{
		Properties prop = new Properties();
		FileInputStream propFile = new FileInputStream("src/test/java/resources/config.properties");
		prop.load(propFile);
		return prop.getProperty(key);
	}

}
