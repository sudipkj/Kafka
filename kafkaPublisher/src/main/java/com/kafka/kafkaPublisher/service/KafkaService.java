package com.kafka.kafkaPublisher.service;

import com.kafka.kafkaPublisher.model.Employee;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {

    @Autowired
    private KafkaTemplate<Integer, String> kafkaTemplate;

    public Employee publishDataToTopic(Employee employee) {

        ProducerRecord<Integer, String> record = new ProducerRecord<>("my_topic", 2, employee.getEmpId(), employee.toString());
        kafkaTemplate.send(record)
                .whenComplete((SendResult<Integer, String> result, Throwable ex) -> {
                    if (ex != null) {
                        System.out.println("Send failed" + ex);

                    } else {
                        System.out.println("Send successfully" + result.getRecordMetadata().offset());
                    }
                });

        return employee;

    }


}
