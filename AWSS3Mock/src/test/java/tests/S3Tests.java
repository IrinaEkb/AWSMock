package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import storage.MockS3Client;

/*
 Tests S3 mock upload / exists / delete operations.
*/

public class S3Tests {

    @Test
    public void testUploadExistsDelete() {
        MockS3Client s3 = new MockS3Client();

        s3.upload("apple.jpg", new byte[]{1});
        Assert.assertTrue(s3.exists("apple.jpg"));

        s3.delete("apple.jpg");
        Assert.assertFalse(s3.exists("apple.jpg"));
    }
}