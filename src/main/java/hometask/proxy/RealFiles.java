package hometask.proxy;

public class RealFiles implements Files {
    @Override
    public void getFile(String path) {
        System.out.println("You received file " + path);
    }
}
