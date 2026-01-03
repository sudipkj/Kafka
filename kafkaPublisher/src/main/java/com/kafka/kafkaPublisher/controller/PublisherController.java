package com.kafka.kafkaPublisher.controller;

import com.kafka.kafkaPublisher.model.Employee;
import com.kafka.kafkaPublisher.service.KafkaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/publish")
public class PublisherController {

    @Autowired
    KafkaService service;

    @PostMapping()
    public ResponseEntity<Employee> addEmployee(@RequestBody Employee employee) {
        return ResponseEntity.ok(service.publishDataToTopic(employee));

    }
}
