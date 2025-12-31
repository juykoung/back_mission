package com.kafka.back.infra.kafka;

import com.kafka.back.standard.event.HasEventName;

public record MyEvent(String msg) implements HasEventName {

}