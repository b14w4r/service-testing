package utils;

import java.io.InputStream;
import java.util.Properties;

public final class Cfg {
  private static final Properties P = new Properties();

  static {
    try (InputStream is = Cfg.class.getClassLoader().getResourceAsStream("config.properties")) {
      if (is != null) P.load(is);
    } catch (Exception e) {
      throw new RuntimeException("Cannot load config.properties", e);
    }
  }

  private static String get(String key, String def) {
    return System.getProperty(key, P.getProperty(key, def));
  }

  public static String webBaseUrl() { return get("web.baseUrl", "https://en.wikipedia.org"); }
  public static String webBrowser() { return get("web.browser", "chrome"); }

  public static String appiumServerUrl() { return get("appium.serverUrl", "http://127.0.0.1:4723"); }
  public static String androidDeviceName() { return get("android.deviceName", "Android Emulator"); }
  public static String androidPlatformVersion() { return get("android.platformVersion", ""); }

  private Cfg() {}
}
