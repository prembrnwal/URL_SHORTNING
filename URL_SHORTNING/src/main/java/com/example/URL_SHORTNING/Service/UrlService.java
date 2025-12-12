package com.example.URL_SHORTNING.Service;

import com.example.URL_SHORTNING.Model.Url;
import com.example.URL_SHORTNING.Model.UrlDto;

public interface UrlService {
    public Url generateShortLink(UrlDto urlDto);
    public Url persistShortLink(Url url);
    public Url getEncodedUrl(String url);
    public void deleteShortLink(Url url);

}