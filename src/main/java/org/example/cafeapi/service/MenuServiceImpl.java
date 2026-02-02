package org.example.cafeapi.service;

import org.example.cafeapi.dto.MenuItemDto;
import org.example.cafeapi.exception.ItemNotFoundException;
import org.example.cafeapi.model.MenuItem;
import org.example.cafeapi.repository.MenuRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuServiceImpl implements MenuService {
    @Autowired
    private MenuRepo repo;

    public MenuItem createItem(MenuItemDto dto){
        MenuItem item=new MenuItem();
        item.setName(dto.getName());
        item.setDescription(dto.getDescription());
        item.setPrice(dto.getPrice());
        item.setSizeAvailable(dto.getSizeAvailable());
        item.setDrinkType(dto.getDrinkType());
        item.setCalories(dto.getCalories());

        return repo.save(item);
    }
    public List<MenuItem> getAllItems(){
        return repo.findAll();
    }

    public MenuItem getItemById(Long id){
        return repo.findById(id)
                .orElseThrow(()-> new ItemNotFoundException("Item not found with id: "+id));

    }

    public void deleteItem(Long id){
        if(!repo.existsById(id)){
            throw new ItemNotFoundException("Cannot delete: Item not found with id: "+ id);

        }
        repo.deleteById(id);
    }


}
