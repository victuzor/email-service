package com.victor.email_service.core;

public record EmailRequest(String to, String subject, String body){
}
