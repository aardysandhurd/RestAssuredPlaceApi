package resources;

import pojo.AddPlace;
import pojo.Location;

import java.util.ArrayList;
import java.util.List;

public class TestDataBuilder {
    public AddPlace addPlacePayLoad(String address, String name, String lang)
    {
        AddPlace p = new AddPlace();
        p.setAccuracy(50);
        p.setAddress(address);
        p.setLanguage(lang);
        p.setPhone_number("+61489789876");
        p.setName(name);
        List<String> myList = new ArrayList<>();
        myList.add("shop");
        myList.add("Rest");
        p.setTypes(myList);
        p.setWebsite("def");
        Location loc = new Location();
        loc.setLat(34.333);
        loc.setLng(-67.2233);
        p.setLocation(loc);
        return p;
    }
        public String deleteRequestPayload(String placeId){
    	return "{\r\n    \"place_id\":\""+placeId+"\"\r\n}";}

}
