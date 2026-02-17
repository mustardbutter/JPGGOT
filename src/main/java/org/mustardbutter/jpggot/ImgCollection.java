package org.mustardbutter.jpggot;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class ImgCollection {

    private static boolean isDebug = false;

    private static HashSet<String> imgSet = new LinkedHashSet<String>(32, 0.75F);

    public static void pushToCollection(String link) {


        imgSet.add(link);
        if (isInDebug()) {
            System.out.println("[+] Adding a new link to hash set " + link);
            System.out.println(imgSet);
        }

    }

    public static void popFromCollection() {
        imgSet.remove(imgSet.size() - 1);
        String oldestLink = imgSet.iterator().next();
        if (isInDebug()) {
            System.out.println("[-] Removing this one as the oldest link from hash set " + oldestLink);
        }
        imgSet.remove(oldestLink);
    }

    public static HashSet<String> getImgSet() {
        return imgSet;
    }

    public static boolean isInDebug() {
        return isDebug;
    }

    public static void setIsDebug(boolean isDebug) {
        ImgCollection.isDebug = isDebug;
    }

}
