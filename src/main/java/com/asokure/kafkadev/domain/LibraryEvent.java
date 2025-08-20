package com.asokure.kafkadev.domain;

public record LibraryEvent(

        Integer LibraryEventId,

        LibraryEventType libraryEventType,
        Book book
) {
}
