package org.mustardbutter.jpggot;

public class ThreadInitialize {
    public static void initThreads(){

            if (ApiPreference.isDiscordAPI()){
                Thread discThread = new Thread();
                discThread.startVirtualThread(DiscordImageStealer.discordConnect());
            }
            if (ApiPreference.isTgApi()){

            }
            if (ApiPreference.isVkAPI()){

            }
    }
}
