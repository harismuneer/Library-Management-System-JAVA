package LMS;

import java.util.ArrayList;

public class HoldRequestOperations {

   private final ArrayList<HoldRequest> holdRequests;

    public HoldRequestOperations()
    {
        holdRequests = new ArrayList<>();
    }

    public ArrayList<HoldRequest> getHoldRequests()
    {
        return holdRequests;
    }

    // adding a hold req.
    public void addHoldRequest(HoldRequest hr)
    {
        holdRequests.add(hr);
    }
    // removing a hold req.
    public void removeHoldRequest()
    {
        if(!holdRequests.isEmpty())
        {
            holdRequests.remove(0);
        }
    }
}
