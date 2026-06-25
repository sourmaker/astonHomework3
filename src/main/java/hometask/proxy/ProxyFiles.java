package hometask.proxy;

import java.util.ArrayList;
import java.util.List;

public class ProxyFiles implements Files {
    private final Files files = new RealFiles();
    private static final List<String> securityFiles;

    static {
        securityFiles = new ArrayList<>();
        securityFiles.add("root_password.png");
        securityFiles.add("secret_file.txt");
    }

    @Override
    public void getFile(String path) throws Exception {
        if (securityFiles.contains(path.toLowerCase())) {
            throw new Exception("Access denied: you need root privileges");
        }
        files.getFile(path);
    }
}
