package lambda;

import events.ImageEvent;
import storage.MockS3Client;

/*
 Simulates Lambda that processes uploaded image and saves processed version back to S3.
*/

public class ImageLambdaHandler {

    private final MockS3Client s3 = new MockS3Client();

    public void handle(ImageEvent event) {
        if (s3.exists(event.fileName)) {
            s3.upload("processed-" + event.fileName, new byte[]{1});
            System.out.println("Image processed " + event.fileName);
        }
    }
}