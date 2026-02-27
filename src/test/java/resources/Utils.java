package resources;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Properties;

public class Utils {
    public static RequestSpecification req;
   static PrintStream log;
   static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");

    {
        try {
            log = new PrintStream(new FileOutputStream(System.getProperty("user.dir")+"/log.txt", true));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public RequestSpecification reqspec()
    {
        log.println("\n=== " + LocalDateTime.now().format(formatter) + " === NEW REQUEST ===");
        req = new RequestSpecBuilder().setBaseUri(getPropertyByKey("baseUri")).addQueryParam("key", "qaclick123")
                .addFilter(RequestLoggingFilter.logRequestTo(log)).addFilter(ResponseLoggingFilter.logResponseTo(log)).setContentType(ContentType.JSON).build();
        return req;
    }

    public  static String getPropertyByKey(String key) {
        Properties prop = new Properties();
        try {
            System.out.println(System.getProperty("user.dir"));
            FileInputStream fin = new FileInputStream(System.getProperty("user.dir") + "/src/test/java/resources/GlobalProperties.properties");

            prop.load(fin);

        } catch (FileNotFoundException fed) {
            System.out.println("No file found");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return prop.getProperty(key);

    }

public String getJsonPathValueByKey(Response resp,String key)
    {
        String respAsString = resp.asString();
        JsonPath jsonPath = new JsonPath(respAsString);
        return jsonPath.get(key).toString();
    }

    public Response methodProcessor(RequestSpecification reqSpec, ApiResources resource, String method)
    {
        Response resp;
        if(method!=null) {
            resp = switch (method.toUpperCase()) {
                case "POST" -> reqSpec.when().post(resource.getResource());
                case "GET" -> reqSpec.when().get(resource.getResource());
                case "DELETE" -> reqSpec.when().delete(resource.getResource());
                default -> throw new IllegalArgumentException("Unsupported HTTP method: " + method);
            };
        } else {
            throw new IllegalArgumentException("HTTP method cannot be null");
        }

        return resp;
    }


}
