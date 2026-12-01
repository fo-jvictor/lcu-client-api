package com.jvictor01.websockets.riot_client;

import com.jvictor01.utils.Logger;

import com.jvictor01.utils.trust_manager.SSLContextFactory;
import com.jvictor01.websockets.lcu.LcuWebsocketEvents;
import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;

import java.net.URI;
import java.nio.ByteBuffer;
import java.util.Map;

public class RiotClientWebSocketClient extends WebSocketClient {
    private final Logger logger;

    public RiotClientWebSocketClient(URI serverUri, Map<String, String> httpHeaders, Logger logger) {
        super(serverUri, httpHeaders);
        setSocketFactory(SSLContextFactory.createTrustAllSSLContext().getSocketFactory());
        this.logger = logger;
    }

    @Override
    public void onOpen(ServerHandshake serverHandshake) {
        System.out.println("Connected to Riot Client websocket.");
        logger.log("Connected to Riot Client websocket.");
        this.send(LcuWebsocketEvents.ON_JSON_API_EVENT);
    }

    @Override
    public void onMessage(String s) {
    }

    @Override
    public void onMessage(ByteBuffer message) {
    }

    @Override
    public void onClose(int i, String s, boolean b) {
        logger.log("Riot Client websocket closed. Code: " + i + ", Reason: " + s);
    }

    @Override
    public void onError(Exception e) {
        logger.log("Riot Client websocket error: " + e);
    }
}
