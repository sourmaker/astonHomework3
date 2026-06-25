package hometask.cof;

public class MoreThreeCharacterWord extends Handler {
    @Override
    public void handleRequest(String request) {
        if (request.length() > 3) {
            System.out.println("MoreThreeCharacterWord - " + request);
        } else if (next != null) {
            next.handleRequest(request);
        }
    }
}
