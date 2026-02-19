package com.compliance.platform.compliance.platform.Scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.compliance.platform.compliance.platform.Service.FdaSyncService;

@Component
public class FdaScheduler {

    private final FdaSyncService syncService;

    public FdaScheduler(FdaSyncService syncService) {
        this.syncService = syncService;
    }

    @Scheduled(cron = "0 0 3 * * ?") // chaque jour à 3h
    public void runDailySync() throws Exception {
        syncService.sync();
    }
}
