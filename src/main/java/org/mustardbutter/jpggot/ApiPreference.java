package org.mustardbutter.jpggot;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ApiPreference extends ConfigReader {

    private static final Properties properties = new Properties();
    private static String cfgName = "JPGGapis.cfg"; //

    private static boolean discordAPI;
    private static boolean tgApi;
    private static boolean vkAPI;

    public static void readApiKeys(){
        try (FileInputStream fis = new FileInputStream(cfgName)) {
            properties.load(fis);
        } catch (FileNotFoundException ex) {
        } catch (IOException ex) {
        }

        usageByAPI();

    }

    public static void usageByAPI() {

        if (!properties.getProperty("discord.bot.token").isEmpty()) {
            setDiscordAPI(true);
            DiscordImageStealer.setToken(properties.getProperty("discord.bot.token"));
        }

        if (!properties.getProperty("tg.bot.token").isEmpty()) {
            setTgApi(true);
        }

        if (!properties.getProperty("vk.api.token").isEmpty()) {
            setVkAPI(true);
        }

    }

    public static boolean isVkAPI() {
        return vkAPI;
    }

    public static void setVkAPI(boolean vkAPIf) {
        vkAPI = vkAPIf;
    }

    public static boolean isTgApi() {
        return tgApi;
    }

    public static void setTgApi(boolean tgApif) {
        tgApi = tgApif;
    }

    public static boolean isDiscordAPI() {
        return discordAPI;
    }

    public static void setDiscordAPI(boolean discordAPIf) {
        discordAPI = discordAPIf;
    }


}
