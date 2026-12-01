package com.advent;

import java.io.IOException;
import java.net.CookieManager;
import java.net.CookieStore;
import java.net.HttpCookie;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class AdventCookieStore implements CookieStore {
  private static final Path COOKIE_FILE = Path.of(".cookie");
  private CookieStore store;

  public AdventCookieStore() throws IOException {
    if (!Files.exists(COOKIE_FILE)) {
      throw new RuntimeException("Cookie file required");
    }
    this.store = new CookieManager().getCookieStore();

    String cookieString = Files.readString(COOKIE_FILE);
    HttpCookie cookie = new HttpCookie("session", cookieString.trim());
    cookie.setDomain(".adventofcode.com");
    cookie.setPath("/");
    cookie.setVersion(0);
    store.add(URI.create("https://adventofcode.com"), cookie);
  }

  @Override
  public void add(URI uri, HttpCookie cookie) {
    store.add(uri, cookie);
  }

  @Override
  public List<HttpCookie> get(URI uri) {
    return store.get(uri);
  }

  @Override
  public List<HttpCookie> getCookies() {
    return store.getCookies();
  }

  @Override
  public List<URI> getURIs() {
    return store.getURIs();
  }

  @Override
  public boolean remove(URI uri, HttpCookie cookie) {
    return store.remove(uri, cookie);
  }

  @Override
  public boolean removeAll() {
    return store.removeAll();
  }
}
