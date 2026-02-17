package org.mustardbutter.jpggot;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
import java.io.FileInputStream;

public class ConfigReader {

    private static final Properties properties = new Properties();
    private static String cfgName = "JPGGConfig.cfg"; //
    private static boolean configExistence = false;

    public static void initialConfig(){

        try (FileInputStream fis = new FileInputStream(cfgName)) {
            setConfigExistence(true);
            properties.load(fis);
        } catch (FileNotFoundException ex) {
            setConfigExistence(false);
        } catch (IOException ex) {

        }

        System.out.println(properties.getProperty("app.name"));
        System.out.println(properties.getProperty("app.description"));
        System.out.println(properties.getProperty("app.version"));

        read();
    }


    public static void read(){
        if(properties.getProperty("app.debug").toString().equals("true")){
            inDebug();
        }
    }

    private static void setConfigExistence(boolean configExistenced) {

        ConfigReader.configExistence = configExistenced;
    }

    private static void inDebug() {
        DiscordImageStealer.setDebug(true);
        ImgCollection.setIsDebug(true);
    }
}
