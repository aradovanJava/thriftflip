package hr.algebra.thriftflip.dto;

import hr.algebra.thriftflip.entity.Item;
import hr.algebra.thriftflip.enums.FlipStatus;
import hr.algebra.thriftflip.enums.ItemCategory;
import hr.algebra.thriftflip.enums.ItemCondition;
import hr.algebra.thriftflip.enums.Marketplace;
import hr.algebra.thriftflip.enums.SourceType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Schema(description = "Thrift-flip item data transfer object")
public record ItemDto(

    // 1
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    Long id,

    // 2
    @NotBlank @Size(max = 200)
    @Schema(description = "Item title", example = "Vintage Carhartt Detroit Jacket")
    String title,

    // 3
    @Size(max = 100)
    @Schema(description = "Brand", example = "Carhartt")
    String brand,

    // 4
    @Size(max = 30)
    @Schema(description = "Size", example = "L")
    String size,

    // 5
    @Size(max = 60)
    @Schema(description = "Colorway", example = "Faded Brown Duck Canvas")
    String colorway,

    // 6
    @NotNull
    @Schema(description = "Category")
    ItemCategory category,

    // 7
    @NotNull
    @Schema(description = "Flip status")
    FlipStatus status,

    // 8
    @NotNull
    @Schema(description = "Condition")
    ItemCondition condition,

    // 9
    @Schema(description = "Where it was sourced")
    SourceType sourceType,

    // 10
    @Schema(description = "Selling marketplace")
    Marketplace marketplace,

    // 11
    @Size(max = 100)
    @Schema(description = "Source location", example = "Oxfam, Camden")
    String sourceLocation,

    // 12
    @Digits(integer = 8, fraction = 2) @DecimalMin("0.0")
    @Schema(description = "Purchase price", example = "8.00")
    BigDecimal purchasePrice,

    // 13
    @Digits(integer = 8, fraction = 2) @DecimalMin("0.0")
    @Schema(description = "Listing price", example = "65.00")
    BigDecimal listingPrice,

    // 14
    @Digits(integer = 8, fraction = 2) @DecimalMin("0.0")
    @Schema(description = "Final sold price", example = "58.00")
    BigDecimal soldPrice,

    // 15
    @Digits(integer = 8, fraction = 2) @DecimalMin("0.0")
    @Schema(description = "Shipping cost", example = "4.50")
    BigDecimal shippingCost,

    // 16
    @Digits(integer = 8, fraction = 2) @DecimalMin("0.0")
    @Schema(description = "Platform fee", example = "5.80")
    BigDecimal platformFee,

    // 17
    @Digits(integer = 8, fraction = 2) @DecimalMin("0.0")
    @Schema(description = "Refurb / cleaning cost", example = "2.00")
    BigDecimal refurbCost,

    // 18
    @Min(0) @Max(100000)
    @Schema(description = "Listing views", example = "1240")
    Integer views,

    // 19
    @Min(0) @Max(100000)
    @Schema(description = "Listing likes", example = "87")
    Integer likes,

    // 20
    @Min(0) @Max(1000)
    @Schema(description = "Offers received", example = "5")
    Integer offersReceived,

    // 21
    @Min(1) @Max(5)
    @Schema(description = "Flip rating 1-5", example = "5")
    Integer flipRating,

    // 22
    @Min(1) @Max(10)
    @Schema(description = "Demand score 1-10", example = "9")
    Integer demandScore,

    // 23
    @Min(1) @Max(10)
    @Schema(description = "Condition score 1-10", example = "8")
    Integer conditionScore,

    // 24
    @Min(1) @Max(10)
    @Schema(description = "Photo quality 1-10", example = "9")
    Integer photoQuality,

    // 25
    @Schema(description = "Staple / hero piece")
    boolean staplePiece,

    // 26
    @Schema(description = "Authenticated / verified")
    boolean authenticated,

    // 27
    @Schema(description = "Part of a bundle deal")
    boolean bundleDeal,

    // 28
    @Schema(description = "Cross-listed on multiple platforms")
    boolean crossListed,

    // 29
    @Schema(description = "Date sourced")
    LocalDate sourcedDate,

    // 30
    @Schema(description = "Date listed")
    LocalDate listedDate,

    // 31
    @Schema(description = "Date sold")
    LocalDate soldDate,

    // 32
    @Size(max = 200)
    @Schema(description = "Mood / vibe tags", example = "Gorpcore, y2k revival, statement piece")
    String moodTags,

    // 33
    @Size(max = 100)
    @Schema(description = "Buyer handle", example = "@vintage_vera")
    String buyerHandle,

    // 34
    @Size(max = 500)
    @Schema(description = "Flaws / defects noted")
    String flawNotes,

    // 35
    @Size(max = 2000)
    @Schema(description = "Listing description copy")
    String listingDescription,

    // 36
    @Size(max = 2000)
    @Schema(description = "Private notes")
    String personalNotes,

    // 37
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    BigDecimal netProfit,

    // 38
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    BigDecimal roiPercent,

    // 39
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    String addedBy,

    // 40
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    LocalDateTime createdAt,

    // 41
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    LocalDateTime updatedAt
) {
    public static ItemDto from(Item i) {
        return new ItemDto(
            i.getId(),                  // 1
            i.getTitle(),               // 2
            i.getBrand(),               // 3
            i.getSize(),                // 4
            i.getColorway(),            // 5
            i.getCategory(),            // 6
            i.getStatus(),              // 7
            i.getCondition(),           // 8
            i.getSourceType(),          // 9
            i.getMarketplace(),         // 10
            i.getSourceLocation(),      // 11
            i.getPurchasePrice(),       // 12
            i.getListingPrice(),        // 13
            i.getSoldPrice(),           // 14
            i.getShippingCost(),        // 15
            i.getPlatformFee(),         // 16
            i.getRefurbCost(),          // 17
            i.getViews(),               // 18
            i.getLikes(),               // 19
            i.getOffersReceived(),      // 20
            i.getFlipRating(),          // 21
            i.getDemandScore(),         // 22
            i.getConditionScore(),      // 23
            i.getPhotoQuality(),        // 24
            i.isStaplePiece(),          // 25
            i.isAuthenticated(),        // 26
            i.isBundleDeal(),           // 27
            i.isCrossListed(),          // 28
            i.getSourcedDate(),         // 29
            i.getListedDate(),          // 30
            i.getSoldDate(),            // 31
            i.getMoodTags(),            // 32
            i.getBuyerHandle(),         // 33
            i.getFlawNotes(),           // 34
            i.getListingDescription(),  // 35
            i.getPersonalNotes(),       // 36
            i.getNetProfit(),           // 37
            i.getRoiPercent(),          // 38
            i.getAddedBy() != null ? i.getAddedBy().getUsername() : null, // 39
            i.getCreatedAt(),           // 40
            i.getUpdatedAt()            // 41
        );
    }

    /**
     * Copies editable fields onto the entity. Read-only/derived components
     * (id, netProfit, roiPercent, addedBy, createdAt, updatedAt) are intentionally skipped.
     */
    public void applyTo(Item i) {
        i.setTitle(title);
        i.setBrand(brand);
        i.setSize(size);
        i.setColorway(colorway);
        i.setCategory(category);
        i.setStatus(status);
        i.setCondition(condition);
        i.setSourceType(sourceType);
        i.setMarketplace(marketplace);
        i.setSourceLocation(sourceLocation);
        i.setPurchasePrice(purchasePrice);
        i.setListingPrice(listingPrice);
        i.setSoldPrice(soldPrice);
        i.setShippingCost(shippingCost);
        i.setPlatformFee(platformFee);
        i.setRefurbCost(refurbCost);
        i.setViews(views);
        i.setLikes(likes);
        i.setOffersReceived(offersReceived);
        i.setFlipRating(flipRating);
        i.setDemandScore(demandScore);
        i.setConditionScore(conditionScore);
        i.setPhotoQuality(photoQuality);
        i.setStaplePiece(staplePiece);
        i.setAuthenticated(authenticated);
        i.setBundleDeal(bundleDeal);
        i.setCrossListed(crossListed);
        i.setSourcedDate(sourcedDate);
        i.setListedDate(listedDate);
        i.setSoldDate(soldDate);
        i.setMoodTags(moodTags);
        i.setBuyerHandle(buyerHandle);
        i.setFlawNotes(flawNotes);
        i.setListingDescription(listingDescription);
        i.setPersonalNotes(personalNotes);
    }
}
