package com.ivanfranchin.producerservice.news.event;

import java.util.UUID;

public record News(String id, NewsType type, Country country, String city, String title) {

  public News(NewsType type, Country country, String city, String title) {
    this(randomUUID(), type, country, city, title);
  }

  public static String randomUUID() {
    return UUID.randomUUID().toString();
  }
}
