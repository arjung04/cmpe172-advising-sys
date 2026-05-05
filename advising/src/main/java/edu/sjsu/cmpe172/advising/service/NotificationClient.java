package edu.sjsu.cmpe172.advising.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

/**
 * Client that calls the external Notification Service.
 * This represents the distribution boundary - the main app treats
 * the notification service as a remote REST service.
 */
@Component
public class NotificationClient {

    private static final Logger log = LoggerFactory.getLogger(NotificationClient.class);

    private final RestTemplate rest = new RestTemplate();
    private final String serviceUrl = "http://localhost:8080/mock-notification/send";

    /**
     * Send a booking confirmation notification.
     * Returns the confirmation ID from the notification service.
     */
    public String sendConfirmation(String studentName, String advisorName,
                                   String appointmentTime, String serviceType) {
        log.info("Calling notification service for student={}", studentName);

        Map<String, String> body = Map.of(
                "studentName",     studentName,
                "advisorName",     advisorName,
                "appointmentTime", appointmentTime,
                "serviceType",     serviceType
        );

        Map response = rest.postForObject(serviceUrl, body, Map.class);
        String confirmationId = (String) response.get("confirmationId");
        log.info("Notification queued with id={}", confirmationId);
        return confirmationId;
    }
}