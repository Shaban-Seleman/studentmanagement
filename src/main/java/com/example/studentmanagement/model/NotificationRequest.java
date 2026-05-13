package com.example.studentmanagement.model;

import java.time.LocalDateTime;
import java.util.Map;

public class NotificationRequest {
    private Long recipientId;
    private String recipientContact; // email or phone number
    private String message;
    private String transactionId;
    private Map<String, Object> metadata;

    public NotificationRequest() {
    }

    public NotificationRequest(Long recipientId, String recipientContact, String message, String transactionId) {
        this.recipientId = recipientId;
        this.recipientContact = recipientContact;
        this.message = message;
        this.transactionId = transactionId;
    }

    public Long getRecipientId() {
        return recipientId;
    }

    public void setRecipientId(Long recipientId) {
        this.recipientId = recipientId;
    }

    public String getRecipientContact() {
        return recipientContact;
    }

    public void setRecipientContact(String recipientContact) {
        this.recipientContact = recipientContact;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public Map<String, Object> getMetadata() {
        return metadata;
    }

    public void setMetadata(Map<String, Object> metadata) {
        this.metadata = metadata;
    }
}
