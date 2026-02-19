package com.compliance.platform.compliance.platform.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.compliance.platform.compliance.platform.Service.FdaSyncService;

@RestController
@RequestMapping("/fda")
public class FdaController {

    private final FdaSyncService syncService;

    public FdaController(FdaSyncService syncService) {
        this.syncService = syncService;
    }

    @GetMapping("/sync")
    public String sync() throws Exception {
        syncService.sync();
        return "FDA Data Synced!";
    }
}

