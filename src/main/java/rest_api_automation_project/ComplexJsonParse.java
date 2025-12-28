package rest_api_automation_project;

import files.payload;
import io.restassured.path.json.JsonPath;

public class ComplexJsonParse {
    public static void main(String[] args)
    {
        JsonPath js = new JsonPath(payload.CoursePrice());
        //Print No of courses returned by API

        int count = js.getInt("courses.size()");
        System.out.println(count);

        //Print Purchase Amount
        int totalAmount = js.getInt("dashboard.purchaseAmount");
        System.out.println(totalAmount);

        //Print Title of the first course
        String titleFirstCourse = js.getString("courses.title[0]");
        System.out.println(titleFirstCourse);

        //Print all course titles and their respective prices
        for (int i = 0; i < count; i++) {
            String courseTitle = js.getString("courses[" + i + "].title");
            int coursePrice = js.getInt("courses[" + i + "].price");

            System.out.println(courseTitle + " : " + coursePrice);
        }

        //Print no of copies sold by RPA Course
        System.out.println("Print No of Copies sold by RPA Course");
        for (int i = 0; i < count; i++) {
            String courseTitle = js.get("courses[" + i + "].title");
            if(courseTitle.equalsIgnoreCase("RPA"))
            {
                int copies = js.get("courses[" + i + "].copies");
                System.out.println(copies);
                break;
            }
        }

    }
}
