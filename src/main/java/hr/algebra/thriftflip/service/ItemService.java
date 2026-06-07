package hr.algebra.thriftflip.service;

import hr.algebra.thriftflip.dto.ItemDto;
import hr.algebra.thriftflip.entity.Item;
import hr.algebra.thriftflip.entity.User;
import hr.algebra.thriftflip.enums.FlipStatus;
import hr.algebra.thriftflip.enums.ItemCategory;
import hr.algebra.thriftflip.enums.Marketplace;
import hr.algebra.thriftflip.repository.ItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ItemService {

    private final ItemRepository itemRepository;

    public ItemService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public List<ItemDto> findAll() {
        return itemRepository.findAllByOrderByStatusAscFlipRatingDescTitleAsc()
            .stream()
            .map(ItemDto::from)
            .toList();
    }

    public ItemDto findById(Long id) {
        return itemRepository.findById(id)
            .map(ItemDto::from)
            .orElseThrow(() -> new NoSuchElementException("Item not found: " + id));
    }

    public List<ItemDto> search(String query, ItemCategory category, Marketplace marketplace, FlipStatus status, boolean staplesOnly) {
        String nq = (query != null && query.isBlank()) ? null : query;
        return itemRepository.search(nq, category, marketplace, status, staplesOnly)
            .stream()
            .map(ItemDto::from)
            .toList();
    }

    @Transactional
    public ItemDto create(ItemDto dto, User creator) {
        Item item = new Item();
        dto.applyTo(item);
        item.setAddedBy(creator);
        return ItemDto.from(itemRepository.save(item));
    }

    @Transactional
    public ItemDto update(Long id, ItemDto dto) {
        Item item = itemRepository.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Item not found: " + id));
        dto.applyTo(item);
        return ItemDto.from(itemRepository.save(item));
    }

    @Transactional
    public void delete(Long id) {
        if (!itemRepository.existsById(id)) {
            throw new NoSuchElementException("Item not found: " + id);
        }
        itemRepository.deleteById(id);
    }
}
