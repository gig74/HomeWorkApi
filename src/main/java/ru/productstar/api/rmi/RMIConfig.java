package ru.productstar.api.rmi;

//import com.edu.bookstatistics.rmi.service.BookRemoteServiceImpl;
//import com.edu.rmi.BookRemoteService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.productstar.api.rmi.service.BookServiceRmiImpl;
import ru.productstar.api.service.BookService;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

@Configuration
public class RMIConfig {

//    private final BookService bookService;
//
//    public RMIConfig(BookService bookService) {
//        this.bookService = bookService;
//    }
//
//    @Bean
//    public Registry registry() throws Exception {
//        Registry registry = LocateRegistry.createRegistry(1099);
//        BookServiceRmi bookServiceRmi = new BookServiceRmiImpl(bookService);
//        registry.rebind("BookServiceRmi", bookServiceRmi);
//        return registry;
//    }
}

