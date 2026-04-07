package com.training.microservices.notification.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.training.microservices.order.event.OrderPlacedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.mail.javamail.MimeMessagePreparator;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationService {

    private final JavaMailSender javaMailSender;

    @KafkaListener(
            topics = "order-placed",
            groupId = "order-service-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void listener(String node) {
        String[] values = node.split("-");
        log.info("Received event: {}", node);
        log.info("Get Message from order-placed topic {}", node );
        MimeMessagePreparator mimeMessagePreparator= mimeMessage -> {
            MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage);
            mimeMessageHelper.setFrom("springshop@gmail.com");
            mimeMessageHelper.setTo(values[1]);
            mimeMessageHelper.setSubject(String.format("Your order with ordernumber %s is placed successfully",values[0]));
            mimeMessageHelper.setText(String.format("""
                            Hi 
                            
                            Your order with order number %s is now placed successfully.

                            Best Regards
                            Spring Shop
                            """,
                   values[0]));
        };
        try{
        javaMailSender.send(mimeMessagePreparator);
        }catch(MailException e){
            log.error("Exception occurred when sending mail", e);
            throw new RuntimeException("Exception occurred when sending mail to springshop@email.com", e);
        }
    }

}
