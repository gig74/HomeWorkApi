package ru.productstar.api.config;

import java.net.URL;

public class SSLConfig {
    public static void setupServerSSL() {
        // Получаем URL файла
        URL keystoreUrl = SSLConfig.class.getClassLoader()
                .getResource("ssl/ssl_for_rmi_keystore.jks");

        if (keystoreUrl != null) {
            // Можно использовать путь к файлу
            String keystorePath = keystoreUrl.getPath();
            System.setProperty("javax.net.ssl.keyStore", keystorePath);
        } else {
            // Fallback на относительный путь
            System.setProperty("javax.net.ssl.keyStore", "ssl/ssl_for_rmi_keystore.jks");
        }

        System.setProperty("javax.net.ssl.keyStorePassword", "changeit");
//        System.setProperty("javax.net.ssl.keyPassword", "changeit"); // Если пароль не совпадает с паролём хранилища

        // Получаем URL файла
        URL truststoreUrl = SSLConfig.class.getClassLoader()
                .getResource("ssl/ssl_for_rmi_truststore.jks");

        if (truststoreUrl != null) {
            // Можно использовать путь к файлу
            String keystorePath = truststoreUrl.getPath();
            System.setProperty("javax.net.ssl.trustStore", keystorePath);
        } else {
            // Fallback на относительный путь
            System.setProperty("javax.net.ssl.trustStore", "ssl/testkeystore.jks");
        }

       System.setProperty("javax.net.ssl.trustStorePassword", "changeit");
//       System.setProperty("javax.net.ssl.trustPassword", "changeit"); // Если пароль не совпадает с паролём хранилища

        System.setProperty("java.rmi.server.hostname", "127.0.0.1"); // Лучше указывать явно, а то не всегда совпадают умолчания у клиента и сервере даже на одной машине
    }
}
