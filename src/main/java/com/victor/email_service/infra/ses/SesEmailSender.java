package com.victor.email_service.infra.ses;

import com.victor.email_service.adapters.EmailSenderGateway;
import com.victor.email_service.core.exceptions.EmailServiceException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.ses.SesClient;
import software.amazon.awssdk.services.ses.model.Body;
import software.amazon.awssdk.services.ses.model.Content;
import software.amazon.awssdk.services.ses.model.Destination;
import software.amazon.awssdk.services.ses.model.Message;
import software.amazon.awssdk.services.ses.model.SendEmailRequest;
import software.amazon.awssdk.services.ses.model.SesException;

@Service
public class SesEmailSender implements EmailSenderGateway {

    private final SesClient sesClient;

    @Value("${aws.ses.from-email}")
    private String fromEmail;

    public SesEmailSender(SesClient sesClient) {
        this.sesClient = sesClient;
    }

    @Override
    public void sendEmail(String to, String subject, String body) {
        try {
            SendEmailRequest request = SendEmailRequest.builder()
                    .source(fromEmail)
                    .destination(
                            Destination.builder()
                                    .toAddresses(to)
                                    .build()
                    )
                    .message(
                            Message.builder()
                                    .subject(
                                            Content.builder()
                                                    .data(subject)
                                                    .build()
                                    )
                                    .body(
                                            Body.builder()
                                                    .text(
                                                            Content.builder()
                                                                    .data(body)
                                                                    .build()
                                                    )
                                                    .build()
                                    )
                                    .build()
                    )
                    .build();

            sesClient.sendEmail(request);

        } catch (SesException exception) {
            throw new EmailServiceException("Falha ao enviar email: " + exception.awsErrorDetails().errorMessage(), exception);
        } catch (Exception exception) {
            throw new EmailServiceException("Falha ao enviar email", exception);
        }
    }
}