package org.kgromov;

import org.kgromov.client.Item;
import org.kgromov.client.ItemServiceImplService;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;

import static java.util.stream.Collectors.joining;

public class Client {
    public static void main(String[] args) throws MalformedURLException {
        URL url = URI.create("http://localhost:8080/ws/ItemService?wsdl").toURL();
        var service = new ItemServiceImplService(url);
        var port = service.getItemServiceImplPort();
        Item itemRequest = buildItemRequest();
        Item addedItem = port.addItem(itemRequest);
        System.out.println("Added item: " + toString(addedItem));
        System.out.println("All items: " + port.getItems().stream().map(Client::toString).collect(joining("\n")));
    }

    private static org.kgromov.client.Item buildItemRequest() {
        org.kgromov.client.Item itemRequest = new org.kgromov.client.Item();
        itemRequest.setId(1);
        itemRequest.setTitle("Item 1");
        itemRequest.setCompleted(true);
        itemRequest.setUserId(1);
        return itemRequest;
    }

    private static String toString(Item item) {
        if (item == null) {
            return "null";
        }
        return "Item [id=" + item.getId() + ", title=" + item.getTitle() + ", completed=" + item.isCompleted() + ", userId=" + item.getUserId() + "]";
    }
}
