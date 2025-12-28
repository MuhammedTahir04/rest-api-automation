package rest_api_automation_project;

import files.ReUsuableMethods;
import files.payload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class DynamicJson {
    @Test(dataProvider = "BooksData")
    public void addBook(String isbn, String aisle)
    {
        RestAssured.baseURI="http://216.10.245.166";
        String response = given().log().all().header("Content-Type","application/json")
                .body(payload.AddBook(isbn,aisle)).
                when()
                .post("Library/Addbook.php")
                .then().assertThat().statusCode(200)
                .extract().response().asString();
        JsonPath js = ReUsuableMethods.rawToJson(response);
        String id = js.get("ID");
        System.out.println(id);

        //DeleteBook
    }
    @DataProvider(name="BooksData")
    public Object[][] getData()
    {
        return new Object[][] {{"odsd","4275"}, {"waret","2525"}, {"dfsf","4353"} };
    }
}
