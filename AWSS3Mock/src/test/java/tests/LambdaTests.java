package tests;

import org.testng.annotations.Test;
import lambda.ImageLambdaHandler;
import events.ImageEvent;
import storage.MockS3Client;

/*
 Tests Lambda image processing flow with logs for clarity.
*/

public class LambdaTests {

    @Test
    public void testImageLambda() {
        MockS3Client s3 = new MockS3Client();
        s3.upload("apple.jpg", new byte[]{1});
        System.out.println("Step 1: Uploaded apple.jpg to mock S3");

        ImageLambdaHandler lambda = new ImageLambdaHandler();
        lambda.handle(new ImageEvent("apple.jpg"));
        System.out.println("Step 2: ImageLambdaHandler processed apple.jpg");

        boolean exists = s3.exists("apple.jpg");
        System.out.println("Step 3: Checking file existence in bucket -> " + exists);
    }
}