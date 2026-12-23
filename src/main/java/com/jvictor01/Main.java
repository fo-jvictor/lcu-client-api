package com.jvictor01;

import com.jvictor01.app_setup.LeagueApisSetup;
import com.jvictor01.app_setup.LeagueConnectionsLifecycleManager;
import com.jvictor01.app_setup.LeagueProcessUtils;
import com.jvictor01.chat.ChatController;
import com.jvictor01.controllers.*;
import com.jvictor01.http.HttpWebClient;
import com.jvictor01.riot_client.RiotSignOnService;
import com.jvictor01.utils.Logger;
import com.jvictor01.websockets.frontend_connection.FrontendWebsocketConnection;
import com.jvictor01.websockets.lcu.LcuWebsocketClient;
import com.jvictor01.websockets.riot_client.RiotClientWebSocketClient;
import com.jvictor01.websockets.riot_messaging_service.RmsService;
import com.sun.net.httpserver.HttpServer;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.util.Map;
import java.util.concurrent.Executors;

import static com.jvictor01.app_setup.LeagueApisSetup.*;

public class Main {
    public static void main(String[] args) throws IOException, AWTException {
        System.out.println("Starting LCUClient...");
        long mainStart = System.currentTimeMillis();

        Logger logger = new Logger();
        ProcessHandle.current().info().startInstant().ifPresent(launch ->
                logger.log("startup: JVM took " + (mainStart - launch.toEpochMilli()) + " ms to reach main"));

        LeagueProcessUtils leagueProcessUtils = new LeagueProcessUtils();
        leagueProcessUtils.setUpLeagueClient();
        logger.log("startup: League client found after " + (System.currentTimeMillis() - mainStart) + " ms");

        LeagueApisSetup leagueApisSetup = new LeagueApisSetup();
        leagueApisSetup.displayConnectionInfo();
        logger.log("startup: QR code shown after " + (System.currentTimeMillis() - mainStart) + " ms");

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/api/lobby", new LobbyController(logger));
        server.createContext("/api/matchmaking", new MatchmakingController(logger));
        server.createContext("/api/summoners", new SummonerController(logger));
        server.createContext("/api/gameflow", new GameFlowController(logger));
        server.createContext("/api/chat", new ChatController(logger));
        server.createContext("/api/client", new ClientController(logger));
        server.createContext("/api/champ-select", new ChampSelectController(logger));
        server.createContext("/api/runes", new RunesController(logger));
        server.createContext("/", new StaticFileHandler());

        server.setExecutor(Executors.newFixedThreadPool(20));
        server.start();

        final FrontendWebsocketConnection websocketServer = new FrontendWebsocketConnection(logger);
        websocketServer.connect();

        try {
            URI lcuWebSocket = new URI("wss://127.0.0.1:" + LCU_SERVER_PORT + "/");
            var lcuWebSocketHeaders = Map.of("Authorization", "Basic " + LCU_AUTHORIZATION_TOKEN);

            URI riotClientWebSocket = new URI("wss://127.0.0.1:" + RIOT_CLIENT_SERVER_PORT + "/");
            var riotClientWebSocketHeaders = Map.of("Authorization", "Basic " + RIOT_CLIENT_AUTH_TOKEN,
                    "Content-Type", "application/json",
                    "Accept", "application/json");


            var lifecycleManager = new LeagueConnectionsLifecycleManager(new HttpWebClient(logger), websocketServer, logger);
            lifecycleManager.start();

            LcuWebsocketClient lcuWebsocketClient = new LcuWebsocketClient(lcuWebSocket, lcuWebSocketHeaders, websocketServer, lifecycleManager, logger);
            lifecycleManager.setLcuWebsocketClient(lcuWebsocketClient);

            RiotClientWebSocketClient riotClientWebSocketClient = new RiotClientWebSocketClient(riotClientWebSocket, riotClientWebSocketHeaders, logger);
            riotClientWebSocketClient.connect();

            RmsService rmsService = new RmsService(new RiotSignOnService(logger), logger);
            rmsService.setupRmsWebsocket();

        } catch (Exception e) {
            e.printStackTrace();
            logger.log("Startup error: " + e);
        }
        logger.log("startup: ready after " + (System.currentTimeMillis() - mainStart) + " ms");

        if (SystemTray.isSupported()) {
            SystemTray tray = SystemTray.getSystemTray();
            PopupMenu popup = new PopupMenu();
            MenuItem exitItem = new MenuItem("Exit");

            exitItem.addActionListener(e -> System.exit(0));
            popup.add(exitItem);

            Image image = ImageIO.read(Main.class.getResourceAsStream("/dummy.png"));
            TrayIcon trayIcon = new TrayIcon(image, "lcu-client-api", popup);
            trayIcon.setImageAutoSize(true);
            tray.add(trayIcon);
        }

    }

}
