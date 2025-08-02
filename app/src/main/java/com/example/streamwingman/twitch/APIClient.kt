package com.example.streamwingman.twitch

import com.github.philippheuer.credentialmanager.domain.OAuth2Credential
import com.github.twitch4j.TwitchClient
import com.github.twitch4j.TwitchClientBuilder
import com.github.twitch4j.chat.TwitchChatBuilder

class APIClient(token: String, twitchName: String) {
    val oauth2Credential: OAuth2Credential = OAuth2Credential("twitch", token)
    val twitchClient: TwitchClient = TwitchClientBuilder.builder()
        .withDefaultAuthToken(oauth2Credential)
        .withEnableHelix(true)
        .build()
    val twitchChat = TwitchChatBuilder.builder()
        .withChatAccount(oauth2Credential)
        .build()

    init {
        twitchClient.clientHelper.enableStreamEventListener("twitch4j");
        twitchClient.clientHelper.enableFollowEventListener("twitch4j");

        twitchClient.chat.joinChannel(twitchName)
    }
}