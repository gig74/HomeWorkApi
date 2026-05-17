package ru.productstar.api.rmi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.productstar.api.model.Book;
import ru.productstar.api.service.BookService;
import ru.productstar.shared.rmi.dto.BookRmi;
import ru.productstar.shared.rmi.service.BookServiceRmi;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import java.util.stream.Collectors;

//extends UnicastRemoteObject
//@Service
public class BookServiceRmiImpl extends UnicastRemoteObject  implements BookServiceRmi {

    private final BookService bookService;


    public BookServiceRmiImpl(BookService bookService) throws RemoteException {
        super(); // обязательно
        this.bookService = bookService;
    }

    @Override
    public List<BookRmi> getAllBooks() throws RemoteException {
        return bookService.getAllBooks().stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<BookRmi> searchBooks(String inventoryNumberPattern, String titlePattern, String authorPattern) {
        return bookService.searchBooks(inventoryNumberPattern,titlePattern,authorPattern).stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public BookRmi getBookById(Long id) throws RemoteException {
        Book book = bookService.getBookById(id);
        return toDTO(book);
    }

    @Override
    public BookRmi createBook(BookRmi bookDTO) throws RemoteException {
        Book book = toEntity(bookDTO);
        book = bookService.createBook(book);
        return toDTO(book);
    }

    @Override
    public BookRmi updateBook(Long id, BookRmi bookDTO) throws RemoteException {
        Book book = toEntity(bookDTO);
        book = bookService.updateBook(id, book);
        return toDTO(book);
    }

    @Override
    public void deleteBook(Long id) throws RemoteException {
        bookService.deleteBook(id);
    }

    @Override
    public long getBookCount() throws RemoteException {
        return bookService.getBookCount();
    }

    private BookRmi toDTO(Book book) {
        BookRmi dto = new BookRmi();
        dto.setId(book.getId());
        dto.setInventoryNumber(book.getInventoryNumber());
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setPublisher(book.getPublisher());
        dto.setPublicationYear(book.getPublicationYear());
        return dto;
    }

    private Book toEntity(BookRmi dto) {
        Book book = new Book();
        book.setId(dto.getId());
        book.setInventoryNumber(dto.getInventoryNumber());
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setPublisher(dto.getPublisher());
        book.setPublicationYear(dto.getPublicationYear());
        return book;
    }

}