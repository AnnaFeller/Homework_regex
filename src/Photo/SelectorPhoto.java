package Photo;

import java.util.ArrayList;
import java.util.List;

public class SelectorPhoto {

    public static String[] selectPictures(String[] pictures, String regExp) {
        List<String> result = new ArrayList<>();

        for (String picture : pictures) {
            if (picture.matches(".*(" + regExp + ").*")) {
                result.add(picture);
            }
        }

        return result.toArray(new String[0]);
    }
}
