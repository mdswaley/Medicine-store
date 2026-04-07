package com.example.shoppingApplication.Service;

import com.example.shoppingApplication.DTO.ShopDTO;
import com.example.shoppingApplication.Repository.ShopRepo;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShopService {
    private ShopRepo shopRepo;
    private ModelMapper modelMapper;

    public List<ShopDTO> getAllProduct(){
        return shopRepo.findAll()
                .stream()
                .map(shopEntity -> modelMapper.map(shopEntity, ShopDTO.class))
                .toList();
    }





}
