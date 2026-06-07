package hr.algebra.thriftflip.controller.rest;

import hr.algebra.thriftflip.dto.ItemDto;
import hr.algebra.thriftflip.entity.User;
import hr.algebra.thriftflip.enums.FlipStatus;
import hr.algebra.thriftflip.enums.ItemCategory;
import hr.algebra.thriftflip.enums.Marketplace;
import hr.algebra.thriftflip.service.ItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/items")
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Items", description = "Thrift-flip item CRUD and search")
public class ItemRestController {

    private final ItemService itemService;

    public ItemRestController(ItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping
    @Operation(summary = "Get all items")
    public ResponseEntity<List<ItemDto>> getAll() {
        return ResponseEntity.ok(itemService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a single item by ID")
    public ResponseEntity<ItemDto> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(itemService.findById(id));
        } catch (NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/search")
    @Operation(summary = "Search items by title, brand, colorway, category, marketplace, status, or staples filter")
    public ResponseEntity<List<ItemDto>> search(
        @RequestParam(required = false) String query,
        @RequestParam(required = false) ItemCategory category,
        @RequestParam(required = false) Marketplace marketplace,
        @RequestParam(required = false) FlipStatus status,
        @RequestParam(defaultValue = "false") boolean staplesOnly
    ) {
        return ResponseEntity.ok(itemService.search(query, category, marketplace, status, staplesOnly));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Add a new item (admin only)")
    public ResponseEntity<ItemDto> create(
        @Valid @RequestBody ItemDto dto,
        @AuthenticationPrincipal User currentUser
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(itemService.create(dto, currentUser));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update an item (admin only)")
    public ResponseEntity<ItemDto> update(
        @PathVariable Long id,
        @Valid @RequestBody ItemDto dto
    ) {
        try {
            return ResponseEntity.ok(itemService.update(id, dto));
        } catch (NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete an item (admin only)")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            itemService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
