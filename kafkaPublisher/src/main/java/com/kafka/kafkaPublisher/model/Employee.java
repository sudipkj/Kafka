package com.kafka.kafkaPublisher.model;

import lombok.Data;
import lombok.Getter;

@Data
public class Employee {
    private int empId;
    private String empName;
    private String empDept;
    private Address empAddress;
}
