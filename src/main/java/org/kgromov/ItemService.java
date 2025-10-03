package org.kgromov;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import jakarta.jws.soap.SOAPBinding;

import java.util.List;

@WebService
//@SOAPBinding(style = SOAPBinding.Style.DOCUMENT, use= SOAPBinding.Use.LITERAL)
public interface ItemService {

    @WebMethod
    List<Item> getItems();

    @WebMethod
    Item getItem(int id);

    @WebMethod
    Item addItem(Item item);

    @WebMethod
    Item updateItem(Item item);

    @WebMethod
    void deleteItem(Item item);
}
