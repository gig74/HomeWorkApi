package ru.productstar.api.rmi.service;

//import com.edu.dto.BookRMI;
//import com.edu.rmi.BookServiceRmi;
import org.springframework.stereotype.Service;
import ru.productstar.api.model.Book;
import ru.productstar.api.service.BookService;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookServiceRmiImpl extends UnicastRemoteObject {  //implements BookRemoteService {

    private final BookService bookService;

    public BookServiceRmiImpl(BookService bookService) throws RemoteException {
        super();
        this.bookService = bookService;
    }

//    @Override
//    public List<BookRMI> getAllBooks() throws RemoteException {
//        return bookService.getAllBooks().stream().map(this::toDTO).collect(Collectors.toList());
//    }
//
//    @Override
//    public List<BookRMI> searchBooks(String inventoryNumberPattern, String titlePattern, String authorPattern) throws RemoteException {
//        return bookService.searchBooks(inventoryNumberPattern,titlePattern,authorPattern).stream().map(this::toDTO).collect(Collectors.toList());
//    }
//
//    @Override
//    public BookRMI getBookById(Long id) throws RemoteException {
//        Book book = bookService.getBookById(id);
//        return toDTO(book);
//    }
//
//    @Override
//    public BookRMI createBook(BookRMI bookDTO) throws RemoteException {
//        Book book = toEntity(bookDTO);
//        book = bookService.addBook(book);
//        return toDTO(book);
//    }
//
//    @Override
//    public BookRMI updateBook(BookRMI bookDTO) throws RemoteException {
//        Book book = toEntity(bookDTO);
//        book = bookService.updateBook(book.getId(), book);
//        return toDTO(book);
//    }
//
//    @Override
//    public void deleteBook(Long id) throws RemoteException {
//        bookService.deleteBook(id);
//    }
//
//    @Override
//    public long getBookCount() throws RemoteException {
//        bookService.getBookCount();
//    }
//
//    private BookRMI toDTO(Book book) {
//        BookRMI dto = new BookRMI();
//        dto.setId(book.getId());
//        dto.setInventoryNumber(book.getInventoryNumber());
//        dto.setTitle(book.getTitle());
//        dto.setAuthor(book.getAuthor());
//        dto.setPublisher(book.getPublisher());
//        dto.setPublicationYear(book.getPublicationYear());
//        return dto;
//    }
//
//    private Book toEntity(BookRMI dto) {
//        Book book = new Book();
//        book.setId(dto.getId());
//        book.setInventoryNumber(dto.getInventoryNumber());
//        book.setTitle(dto.getTitle());
//        book.setAuthor(dto.getAuthor());
//        book.setPublisher(dto.getPublisher());
//        book.setPublicationYear(dto.getPublicationYear());
//        return book;
//    }

}