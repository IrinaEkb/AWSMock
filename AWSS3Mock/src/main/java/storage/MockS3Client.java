package storage;

import java.util.HashMap;
import java.util.Map;

/*
 Simulates AWS S3 bucket storage.
 In real AWS this would use AWS SDK S3 client.
 Here we store objects in memory Map to simulate PUT, HEAD, DELETE operations.
*/

public class MockS3Client {

    private static final Map<String, byte[]> bucket = new HashMap<>();

    public void upload(String key, byte[] data) {
        bucket.put(key, data);
    }

    public boolean exists(String key) {
        return bucket.containsKey(key);
    }

    public void delete(String key) {
        bucket.remove(key);
    }
}