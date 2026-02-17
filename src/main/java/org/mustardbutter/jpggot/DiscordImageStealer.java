package org.mustardbutter.jpggot;

import discord4j.core.DiscordClientBuilder;
import discord4j.core.GatewayDiscordClient;
import discord4j.core.event.domain.message.MessageCreateEvent;

import java.util.Random;


public class DiscordImageStealer {

    private static String token;

    private static boolean debug = false;

    public static Runnable discordConnect(){
        GatewayDiscordClient client = DiscordClientBuilder.create(getToken()).build().login().block();

        onMessageResolve(client);

        client.onDisconnect().block();
        return null;
    }

    private static void onMessageResolve(GatewayDiscordClient client)
    {
        client.getEventDispatcher().on(MessageCreateEvent.class).subscribe(event -> {
            var attachments = event.getMessage().getAttachments();
            attachments.forEach(attachment -> {

                if ((attachment.getContentType().toString().contains("image")))
                {
                    if (isDebug()){
                        System.out.println("Look! a Picture!");
                        System.out.println(attachment.getUrl());
                        event.getMessage().getChannel().block().createMessage("Listed picture  " + attachment.getUrl()).subscribe();
                    }

                    pushLinkOut(attachment.getUrl());
                }
            });

            if (isDebug()) {
                if (event.getMessage().getContent().contains("[ping")) {
                    event.getMessage().getChannel().block().createMessage("Ping : " + new Random().nextInt(20, 1488)).subscribe();
                }
            }
        });
    }

    private static void pushLinkOut(String link){
        ImgCollection.pushToCollection(link);
    }

    public static String getToken() {
        return token;
    }

    public static void setToken(String takenToken) {
        token = takenToken;
    }

    public static boolean isDebug() {
        return debug;
    }

    public static void setDebug(boolean debug) {
        DiscordImageStealer.debug = debug;
    }
}
