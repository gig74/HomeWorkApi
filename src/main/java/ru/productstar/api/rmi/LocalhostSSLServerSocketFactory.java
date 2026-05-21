package ru.productstar.api.rmi;

import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLServerSocketFactory;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.rmi.server.RMIServerSocketFactory;

public class LocalhostSSLServerSocketFactory implements RMIServerSocketFactory {

    private final SSLServerSocketFactory sslFactory;

    public LocalhostSSLServerSocketFactory() {
        // Используем стандартную SSL-фабрику, настроенную через системные свойства
        this.sslFactory = (SSLServerSocketFactory) SSLServerSocketFactory.getDefault();
    }

    // Для более тонкой настройки (например, указать конкретные протоколы)
    public LocalhostSSLServerSocketFactory(SSLServerSocketFactory factory) {
        this.sslFactory = factory;
    }

    @Override
    public ServerSocket createServerSocket(int port) throws IOException {
        // Сначала создаём SSL-сокет через стандартную фабрику
        SSLServerSocket sslSocket = (SSLServerSocket) sslFactory.createServerSocket();

        // Привязываем его к 127.0.0.1
        sslSocket.bind(new java.net.InetSocketAddress(InetAddress.getByName("127.0.0.1"), port));

        // Опционально: включаем requirement клиентского сертификата (если нужно)
        // sslSocket.setNeedClientAuth(true);

        return sslSocket;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (obj == this) return true;
        return obj.getClass() == this.getClass();
    }

    @Override
    public int hashCode() {
        return this.getClass().hashCode();
    }
}