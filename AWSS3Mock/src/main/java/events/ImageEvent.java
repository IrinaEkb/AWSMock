package events;

/*
 Represents image upload event that would trigger image processing Lambda.
*/

public class ImageEvent {

    public String fileName;

    public ImageEvent(String fileName) {

        this.fileName = fileName;
    }
}