package hr.algebra.thriftflip.controller.mvc;

import hr.algebra.thriftflip.dto.ItemDto;
import hr.algebra.thriftflip.entity.User;
import hr.algebra.thriftflip.enums.FlipStatus;
import hr.algebra.thriftflip.enums.ItemCategory;
import hr.algebra.thriftflip.enums.ItemCondition;
import hr.algebra.thriftflip.enums.Marketplace;
import hr.algebra.thriftflip.enums.SourceType;
import hr.algebra.thriftflip.service.ItemService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.NoSuchElementException;

@Controller
@RequestMapping("/items")
public class ItemMvcController {

    private final ItemService itemService;

    public ItemMvcController(ItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping
    public String list(
        @RequestParam(required = false) String query,
        @RequestParam(required = false) ItemCategory category,
        @RequestParam(required = false) Marketplace marketplace,
        @RequestParam(required = false) FlipStatus status,
        @RequestParam(defaultValue = "false") boolean staplesOnly,
        Model model
    ) {
        boolean searching = query != null || category != null || marketplace != null || status != null || staplesOnly;
        model.addAttribute("items", searching
            ? itemService.search(query, category, marketplace, status, staplesOnly)
            : itemService.findAll());
        addEnumsToModel(model);
        model.addAttribute("query", query);
        model.addAttribute("selectedCategory", category);
        model.addAttribute("selectedMarketplace", marketplace);
        model.addAttribute("selectedStatus", status);
        model.addAttribute("staplesOnly", staplesOnly);
        return "items/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        try {
            model.addAttribute("item", itemService.findById(id));
            return "items/detail";
        } catch (NoSuchElementException e) {
            return "redirect:/items";
        }
    }

    @GetMapping("/new")
    @PreAuthorize("hasRole('ADMIN')")
    public String newForm(Model model) {
        model.addAttribute("item", emptyDto());
        addEnumsToModel(model);
        model.addAttribute("editMode", false);
        return "items/form";
    }

    @PostMapping("/new")
    @PreAuthorize("hasRole('ADMIN')")
    public String create(
        @Valid @ModelAttribute("item") ItemDto dto,
        BindingResult result,
        @AuthenticationPrincipal User currentUser,
        Model model,
        RedirectAttributes redirectAttributes
    ) {
        if (result.hasErrors()) {
            addEnumsToModel(model);
            model.addAttribute("editMode", false);
            return "items/form";
        }
        itemService.create(dto, currentUser);
        redirectAttributes.addFlashAttribute("successMessage", "Item added to your flips.");
        return "redirect:/items";
    }

    @GetMapping("/edit/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String editForm(@PathVariable Long id, Model model) {
        try {
            model.addAttribute("item", itemService.findById(id));
            addEnumsToModel(model);
            model.addAttribute("editMode", true);
            return "items/form";
        } catch (NoSuchElementException e) {
            return "redirect:/items";
        }
    }

    @PostMapping("/edit/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String update(
        @PathVariable Long id,
        @Valid @ModelAttribute("item") ItemDto dto,
        BindingResult result,
        Model model,
        RedirectAttributes redirectAttributes
    ) {
        if (result.hasErrors()) {
            addEnumsToModel(model);
            model.addAttribute("editMode", true);
            return "items/form";
        }
        itemService.update(id, dto);
        redirectAttributes.addFlashAttribute("successMessage", "Item updated.");
        return "redirect:/items";
    }

    @PostMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        itemService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Item removed.");
        return "redirect:/items";
    }

    private void addEnumsToModel(Model model) {
        model.addAttribute("categories", ItemCategory.values());
        model.addAttribute("marketplaces", Marketplace.values());
        model.addAttribute("statuses", FlipStatus.values());
        model.addAttribute("conditions", ItemCondition.values());
        model.addAttribute("sourceTypes", SourceType.values());
    }

    /**
     * Build an empty ItemDto for the "new" form. Argument count and order MUST match
     * the 41 components in {@link ItemDto}; the numbers below correspond to the
     * numbered comments in that record's declaration.
     */
    private static ItemDto emptyDto() {
        return new ItemDto(
            null,   //  1 id
            "",     //  2 title
            "",     //  3 brand
            "",     //  4 size
            "",     //  5 colorway
            null,   //  6 category
            null,   //  7 status
            null,   //  8 condition
            null,   //  9 sourceType
            null,   // 10 marketplace
            "",     // 11 sourceLocation
            null,   // 12 purchasePrice
            null,   // 13 listingPrice
            null,   // 14 soldPrice
            null,   // 15 shippingCost
            null,   // 16 platformFee
            null,   // 17 refurbCost
            null,   // 18 views
            null,   // 19 likes
            null,   // 20 offersReceived
            null,   // 21 flipRating
            null,   // 22 demandScore
            null,   // 23 conditionScore
            null,   // 24 photoQuality
            false,  // 25 staplePiece
            false,  // 26 authenticated
            false,  // 27 bundleDeal
            false,  // 28 crossListed
            null,   // 29 sourcedDate
            null,   // 30 listedDate
            null,   // 31 soldDate
            "",     // 32 moodTags
            "",     // 33 buyerHandle
            "",     // 34 flawNotes
            "",     // 35 listingDescription
            "",     // 36 personalNotes
            null,   // 37 netProfit (derived, read-only)
            null,   // 38 roiPercent (derived, read-only)
            null,   // 39 addedBy
            null,   // 40 createdAt
            null    // 41 updatedAt
        );
    }
}
