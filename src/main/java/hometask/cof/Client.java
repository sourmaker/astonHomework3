package hometask.cof;

import java.util.ArrayList;
import java.util.Collections;

public class Client {
    public static void clientStart() {
        Handler lessThreeCharacterHandler = new LessThreeCharacterWord();
        Handler moreThreeCharacterHandler = new MoreThreeCharacterWord();
        Handler threeCharacterHandler = new ThreeCharacterWord();

        lessThreeCharacterHandler.setNext(moreThreeCharacterHandler);
        moreThreeCharacterHandler.setNext(threeCharacterHandler);

        var words = new ArrayList<String>();
        Collections.addAll(words
                , "Tom", "Alex", "Max", "Olivia", "George", "Mo", "Jack");

        words.forEach(lessThreeCharacterHandler::handleRequest);
    }
}
