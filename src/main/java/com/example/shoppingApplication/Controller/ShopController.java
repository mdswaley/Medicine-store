package com.example.shoppingApplication.Controller;

import com.example.shoppingApplication.DTO.ShopDTO;
import com.example.shoppingApplication.Service.ShopService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/Product")
public class ShopController {
    private ShopService shopService;

    @GetMapping("/allProduct")
    public ResponseEntity<List<ShopDTO>> getAllProduct(){
        return ResponseEntity.ok(shopService.getAllProduct());
    }
}
