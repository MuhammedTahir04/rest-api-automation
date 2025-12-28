package rest_api_automation_project;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import java.io.File;

import static io.restassured.RestAssured.*;

public class BugTest {
    public static void main(String[] args) {
         RestAssured.baseURI="https://muhammedtahirkhalid80.atlassian.net/";
        String createIssueResponse = given()
                .header("Content-Type","application/json")
                .header("Authorization","Basic bXVoYW1tZWR0YWhpcmtoYWxpZDgwQGdtYWlsLmNvbTpBVEFUVDN4RmZHRjBCMHFYc3UxUGdDemNHeUotakdnZVdsdjllS3YwZmJ4bm0wTHVlN00xR3Z3Q2RsSHJkVFdLNWkydUNZamJpLWI0aUNmNkVkcXdwRC1lN2l2TnpfLUtRZERqbHRic2VoUy1BeE5JTXNjVzRoNGg1UU5tVUhiQkxzdGxUNkxrZi1Ob3Z1cUNQemN5WWJmX2J4Mk02WVlRUUszZUxMZXRibTZqV0V3ektsWXVfU289ODNFREUwMUI=")
                .body("{\n" +
                        "    \"fields\": {\n" +
                        "       \"project\":\n" +
                        "       {\n" +
                        "          \"key\": \"DEV\"\n" +
                        "       },\n" +
                        "       \"summary\": \"Website items are not working - automation Rest Assured\",\n" +
                        "       \"issuetype\": {\n" +
                        "          \"name\": \"Bug\"\n" +
                        "       }\n" +
                        "   }\n" +
                        "}\n")
                .log().all()
                .post("rest/api/3/issue")
                .then().log().all().assertThat().statusCode(201).contentType("application/json")
                .extract().response().asString();

        JsonPath js = new JsonPath(createIssueResponse);
        String issueId = js.getString("id");
        System.out.println(issueId);

        //Add Attachment
        given()
                .pathParam("key",issueId)
                .header("X-Atlassian-Token","no-check")
                .header("Authorization","Basic bXVoYW1tZWR0YWhpcmtoYWxpZDgwQGdtYWlsLmNvbTpBVEFUVDN4RmZHRjBCMHFYc3UxUGdDemNHeUotakdnZVdsdjllS3YwZmJ4bm0wTHVlN00xR3Z3Q2RsSHJkVFdLNWkydUNZamJpLWI0aUNmNkVkcXdwRC1lN2l2TnpfLUtRZERqbHRic2VoUy1BeE5JTXNjVzRoNGg1UU5tVUhiQkxzdGxUNkxrZi1Ob3Z1cUNQemN5WWJmX2J4Mk02WVlRUUszZUxMZXRibTZqV0V3ektsWXVfU289ODNFREUwMUI=")
                .multiPart("file",new File(("C:/Users/mdtah/Downloads/VDM 13TH EDITION B3 RESULTS.jpg")))
                .log().all().post("rest/api/3/issue/{key}/attachments")
                .then().log().all().assertThat().statusCode(200);

        //GetBug Details
        String getIssueResponse = given()
                .pathParam("key",issueId)
                .header("Authorization","Basic bXVoYW1tZWR0YWhpcmtoYWxpZDgwQGdtYWlsLmNvbTpBVEFUVDN4RmZHRjBCMHFYc3UxUGdDemNHeUotakdnZVdsdjllS3YwZmJ4bm0wTHVlN00xR3Z3Q2RsSHJkVFdLNWkydUNZamJpLWI0aUNmNkVkcXdwRC1lN2l2TnpfLUtRZERqbHRic2VoUy1BeE5JTXNjVzRoNGg1UU5tVUhiQkxzdGxUNkxrZi1Ob3Z1cUNQemN5WWJmX2J4Mk02WVlRUUszZUxMZXRibTZqV0V3ektsWXVfU289ODNFREUwMUI=")
                .log().all()
                .when().get("rest/api/3/issue/{key}")
                .then().log().all().assertThat().statusCode(200).extract().response().asString();

        JsonPath getJs = new JsonPath(getIssueResponse);

        //Get Number of attachements
        int attachmentCount = getJs.getInt("fields.attachment.size()");
        System.out.println("Total attachments: " + attachmentCount);

        //Expected FileName
        String expectedFileName = "VDM 13TH EDITION B3 RESULTS.jpg";

        boolean fileFound = false;

        // Loop through attachments
        for (int i = 0; i < attachmentCount; i++) {
            String actualFileName = getJs.getString("fields.attachment[" + i + "].filename");
            System.out.println("Found attachment: " + actualFileName);

            if (actualFileName.equals(expectedFileName)) {
                fileFound = true;
                break;
            }
        }
        // Final validation
        if (fileFound) {
            System.out.println("PASS: Attachment filename matched");
        } else {
            System.out.println("FAIL: Attachment filename NOT found");
        }


    }
}
