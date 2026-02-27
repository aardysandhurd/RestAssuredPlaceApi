package stepDefinitions;

import io.cucumber.java.Before;

public class Hooks {
    @Before("@DeletePlace")
    public void beforeDelete()
    {
        StepDefinitions stepDef = new StepDefinitions();
        if(StepDefinitions.placeId == null)
        {
            stepDef.add_place_payload_with("Stafford", "English", "Australia");
            stepDef.user_calls_with_http_request("ADD_PLACE", "POST");
            stepDef.verifyPlace_idCreatedIsMapped("Stafford", "getPlaceAPI");
        }
    }

}
