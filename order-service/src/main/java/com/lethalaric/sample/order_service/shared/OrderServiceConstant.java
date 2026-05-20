package com.lethalaric.sample.order_service.shared;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.time.format.DateTimeFormatter;
import java.util.Random;

public class OrderServiceConstant {
    public static final DateTimeFormatter DATE_TIMESTAMP_FORMAT = DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS");
    public static final Random RAND = new Random();
    public static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private OrderServiceConstant(){}
}
