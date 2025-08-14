package com.redaccion.monitor.web_monitor.controller;

import com.redaccion.monitor.web_monitor.config.MonitorProperties;
import com.redaccion.monitor.web_monitor.service.NotificationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class SettingsController {
    private final MonitorProperties props;
    private final NotificationService notif;

    public SettingsController(MonitorProperties props, NotificationService notif) {
        this.props = props;
        this.notif = notif;
    }

    @GetMapping("/settings")
    public String settings(Model model) {
        model.addAttribute("props", props);
        return "settings";
    }

    @PostMapping("/settings/test-email")
    public String testEmail() {
        notif.sendTestEmail();
        return "redirect:/settings?ok";
    }
}
