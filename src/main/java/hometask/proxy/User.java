package hometask.proxy;

public class User {
    public static void proxyStart() {
        Files files = new ProxyFiles();
        try {
            files.getFile("home/myHomework");
            files.getFile("root_password.png");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
