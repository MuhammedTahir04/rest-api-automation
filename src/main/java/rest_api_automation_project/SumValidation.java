package rest_api_automation_project;

import files.payload;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;

public class SumValidation {
    @Test
    public void sumOfCourses()
    {
        JsonPath js = new JsonPath(payload.CoursePrice());
        int count = js.getInt("courses.size()");
        int totalAmount = js.getInt("dashboard.purchaseAmount");
        int calculatedAmount = 0;
        for(int i = 0; i < count; i++) {
            int price = js.getInt("courses[" + i + "].price");
            int copies = js.getInt("courses[" + i + "].copies");
            calculatedAmount = calculatedAmount + (price * copies);
        }
        System.out.println("Calcuated Total Amount: " + calculatedAmount);
        if (calculatedAmount == totalAmount){
            System.out.println("PASS: Calculated amount matches the Purchase Amount");
        } else {
            System.out.println("FAIL: Calculated amount does not matches with the Purchase Amount");
        }
    }

}
