package org.example.cafeapi.service;

import org.example.cafeapi.dto.MenuItemDto;
import org.example.cafeapi.model.MenuItem;

import java.awt.*;
import java.util.List;

public interface MenuService {
    MenuItem createItem(MenuItemDto dto);
    List<MenuItem> getAllItems();
    MenuItem getItemById(Long id);
    void deleteItem(Long id);
}
