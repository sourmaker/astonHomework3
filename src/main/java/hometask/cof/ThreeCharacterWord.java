package hometask.cof;

public class ThreeCharacterWord extends Handler {
    @Override
    public void handleRequest(String request) {
        if (request.length() == 3) {
            System.out.println("ThreeCharacterWord - " + request);
        } else if (next != null) {
            next.handleRequest(request);
        }
    }
}
