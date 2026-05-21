package ru.productstar.api.rmi;

import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import ru.productstar.api.rmi.service.BookServiceRmiImpl;
import ru.productstar.api.service.BookService;
import ru.productstar.shared.rmi.service.BookServiceRmi;

import javax.rmi.ssl.SslRMIClientSocketFactory;
import javax.rmi.ssl.SslRMIServerSocketFactory;
import java.net.InetSocketAddress;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.RMIServerSocketFactory;
import java.rmi.server.UnicastRemoteObject;

@Configuration
public class RMIConfig {

    @Bean
    public BookServiceRmi bookServiceRmi(BookService bookService) { // Spring автоматически находит по умолчанию bean PasswordEncoder.class
        return new BookServiceRmiImpl(bookService);
    }

    // Создаем кастомную фабрику серверных сокетов с SSL
    @Bean
    public RMIServerSocketFactory ssf() {
        return new LocalhostSSLServerSocketFactory();
    }
    // Создаем фабрику клиентских сокетов с SSL
    @Bean
    public SslRMIClientSocketFactory csf() {
        return new SslRMIClientSocketFactory();
    }

    // Создаем SSL-реестр, передавая фабрики
    @Bean
    public Registry rmiRegistry(RMIServerSocketFactory ssf, SslRMIClientSocketFactory csf) throws RemoteException {
        return LocateRegistry.createRegistry(1099, csf, ssf);
    }

    @Bean
    public Remote rmiStub(Registry rmiRegistry, BookServiceRmi bookServiceRmi,
                       RMIServerSocketFactory ssf, SslRMIClientSocketFactory csf) throws RemoteException {
        // Экспортируем удаленный объект
        Remote rmiStub = UnicastRemoteObject.exportObject(bookServiceRmi, 0, csf, ssf);
        // Регистрируем в SSL-реестре
        rmiRegistry.rebind("BookServiceRmi", rmiStub);
        return rmiStub;
    }

}

