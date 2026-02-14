package com.unchk.back_portail_un_chk.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin(origins = "http://localhost:4200")
public class NotificationController {

    @GetMapping("/unread")
    public ResponseEntity<List<Map<String, Object>>> getUnreadNotifications() {
        List<Map<String, Object>> notifications = new ArrayList<>();
        
        Map<String, Object> notif1 = new HashMap<>();
        notif1.put("id", 1);
        notif1.put("message", "Nouveau devoir disponible en IHM");
        notif1.put("read", false);
        notif1.put("date", System.currentTimeMillis());
        
        notifications.add(notif1);
        
        return ResponseEntity.ok(notifications);
    }

    @PutMapping("/{id}/read")
    public ResponseEntity<?> markAsRead(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Notification marquée comme lue");
        return ResponseEntity.ok(response);
    }
}
