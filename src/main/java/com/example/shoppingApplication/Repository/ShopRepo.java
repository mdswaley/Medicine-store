package com.example.shoppingApplication.Repository;

import com.example.shoppingApplication.Entity.ShopEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShopRepo extends JpaRepository<ShopEntity, Long> {
}
