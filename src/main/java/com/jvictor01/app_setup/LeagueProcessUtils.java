package com.jvictor01.app_setup;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Optional;

public class LeagueProcessUtils {

    private final LeagueApisSetup leagueApisSetup = new LeagueApisSetup();

    public boolean isLeagueUxRunning() {
        boolean foundByProcessHandle = ProcessHandle.allProcesses()
                .map(process -> process.info().command())
                .flatMap(Optional::stream)
                .anyMatch(command -> command.toLowerCase().endsWith("leagueclientux.exe"));

        if (foundByProcessHandle) {
            return true;
        }

        Runtime runtime = Runtime.getRuntime();
        String[] str = {"tasklist"};
        try {
            Process exec = runtime.exec(str);
            BufferedReader reader = new BufferedReader(new InputStreamReader(exec.getInputStream()));

            String line;
            while ((line = reader.readLine()) != null) {
                if (line.toLowerCase().contains("leagueclientux.exe")) {
                    return true;
                }
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    public void setUpLeagueClient() {
        boolean leagueUxRunning = isLeagueUxRunning();

        while (!leagueUxRunning) {
            try {
                System.out.println("Waiting for League UX to start...");
                Thread.sleep(5000);
                leagueUxRunning = isLeagueUxRunning();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        System.out.println("League UX is running.");
        try {
            leagueApisSetup.setupLcuAndRiotApis();
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }


}
