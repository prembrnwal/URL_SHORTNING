package com.example.URL_SHORTNING.Model;

import java.time.LocalDateTime;

public class UrlResponseDto
{
    private String oriiginalUrl;
    private String shortLink;
    private LocalDateTime expirationDate;

    public UrlResponseDto() {
        this.oriiginalUrl = oriiginalUrl;
        this.shortLink = shortLink;
        this.expirationDate = expirationDate;
    }

    public String getOriiginalUrl() {
        return oriiginalUrl;
    }

    public void setOriiginalUrl(String oriiginalUrl) {
        this.oriiginalUrl = oriiginalUrl;
    }

    public String getShortLink() {
        return shortLink;
    }

    public void setShortLink(String shortLink) {
        this.shortLink = shortLink;
    }

    public LocalDateTime getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(LocalDateTime expirationDate) {
        this.expirationDate = expirationDate;
    }

    @Override
    public String toString() {
        return "UrlResponseDto{" +
                "oriiginalUrl='" + oriiginalUrl + '\'' +
                ", shortLink='" + shortLink + '\'' +
                ", expirationDate=" + expirationDate +
                '}';
    }
}
