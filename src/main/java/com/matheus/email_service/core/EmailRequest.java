package com.matheus.email_service.core;

public record EmailRequest(String to,String subject, String body) {
}
