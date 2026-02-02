package org.example.cafeapi.controller;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.example.cafeapi.dto.MenuItemDto;
import org.example.cafeapi.exception.ItemNotFoundException;
import org.example.cafeapi.model.MenuItem;
import org.example.cafeapi.service.MenuServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;


@RestController
@RequestMapping("/api/menu")
public class MenuController {
    @Autowired
    private MenuServiceImpl menuService;

    @Autowired
    private Validator validator;

    @PostMapping
    public ResponseEntity<?> addItem(@RequestBody MenuItemDto dto) {
        Set<ConstraintViolation<MenuItemDto>> violations = validator.validate(dto);
        if(!violations.isEmpty()) {
            Map<String,String> errors = new HashMap<>();
            for(ConstraintViolation<MenuItemDto> violation : violations) {
                errors.put(violation.getPropertyPath().toString(), violation.getMessage());
            }
            return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
        }
        MenuItem savedItem=menuService.createItem(dto);
        return new ResponseEntity<>(savedItem, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<?> getAllItems(){
        return ResponseEntity.ok(menuService.getAllItems());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MenuItem> getItemById(@PathVariable Long id){
        return ResponseEntity.ok(menuService.getItemById(id));

    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteItemById(@PathVariable Long id){
        menuService.deleteItem(id);
        return ResponseEntity.ok("Item deleted successfully");
    }

    @ExceptionHandler(ItemNotFoundException.class)
    public ResponseEntity<String> handleItemNotFoundException(ItemNotFoundException e){
        return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
    }
}
