package com.duzepesqueiro;

import com.duzepesqueiro.domain.vendas.model.SaleItem;
import com.duzepesqueiro.domain.vendas.repository.SaleItemRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class RepositoryTest {

    @Autowired
    private SaleItemRepository itemRepo;

    @Test
    void testSaveAndFind() {
        SaleItem item = new SaleItem();
        item.setName("Fishing Line Premium 500m");
        item.setDescription("High-strength monofilament line, 0.30mm diameter");
        item.setPrice(24.99);
        item.setStock(25);
        item.setImage("https://images.unsplash.com/photo-1544551763-46a013bb70d5?w=500&h=500&fit=crop");

        itemRepo.save(item);

        Optional<SaleItem> found = itemRepo.findById(item.getId());
        assertTrue(found.isPresent());
        assertEquals("Fishing Line Premium 500m", found.get().getName());
    }
}

