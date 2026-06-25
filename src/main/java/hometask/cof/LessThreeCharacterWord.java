package hometask.cof;

public class LessThreeCharacterWord extends Handler {
    @Override
    public void handleRequest(String request) {
        if (request.length() < 3) {
            System.out.println("LessThreeCharacterWord - " + request);
        } else if (next != null) {
            next.handleRequest(request);
        }
    }
}
