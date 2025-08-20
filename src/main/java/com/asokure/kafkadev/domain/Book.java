package com.asokure.kafkadev.domain;

public record Book(

        Integer bookId,

        String bookName,

        String bookAuthor
) {
}
