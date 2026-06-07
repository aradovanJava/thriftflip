package hr.algebra.thriftflip.entity;

import hr.algebra.thriftflip.enums.FlipStatus;
import hr.algebra.thriftflip.enums.ItemCategory;
import hr.algebra.thriftflip.enums.ItemCondition;
import hr.algebra.thriftflip.enums.Marketplace;
import hr.algebra.thriftflip.enums.SourceType;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "items")
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 200)
    @Column(nullable = false, length = 200)
    private String title;

    @Size(max = 100)
    private String brand;

    @Size(max = 30)
    private String size;

    @Size(max = 60)
    private String colorway;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ItemCategory category;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FlipStatus status;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ItemCondition condition;

    @Enumerated(EnumType.STRING)
    private SourceType sourceType;

    @Enumerated(EnumType.STRING)
    private Marketplace marketplace;

    @Size(max = 100)
    private String sourceLocation;

    @Digits(integer = 8, fraction = 2)
    @DecimalMin("0.0")
    private BigDecimal purchasePrice;

    @Digits(integer = 8, fraction = 2)
    @DecimalMin("0.0")
    private BigDecimal listingPrice;

    @Digits(integer = 8, fraction = 2)
    @DecimalMin("0.0")
    private BigDecimal soldPrice;

    @Digits(integer = 8, fraction = 2)
    @DecimalMin("0.0")
    private BigDecimal shippingCost;

    @Digits(integer = 8, fraction = 2)
    @DecimalMin("0.0")
    private BigDecimal platformFee;

    @Digits(integer = 8, fraction = 2)
    @DecimalMin("0.0")
    private BigDecimal refurbCost;

    @Min(0) @Max(100000)
    private Integer views;

    @Min(0) @Max(100000)
    private Integer likes;

    @Min(0) @Max(1000)
    private Integer offersReceived;

    @Min(1) @Max(5)
    private Integer flipRating;

    @Min(1) @Max(10)
    private Integer demandScore;

    @Min(1) @Max(10)
    private Integer conditionScore;

    @Min(1) @Max(10)
    private Integer photoQuality;

    @Column(nullable = false)
    private boolean staplePiece = false;

    @Column(nullable = false)
    private boolean authenticated = false;

    @Column(nullable = false)
    private boolean bundleDeal = false;

    @Column(nullable = false)
    private boolean crossListed = false;

    private LocalDate sourcedDate;
    private LocalDate listedDate;
    private LocalDate soldDate;

    @Size(max = 200)
    private String moodTags;

    @Size(max = 100)
    private String buyerHandle;

    @Size(max = 500)
    @Column(length = 500)
    private String flawNotes;

    @Size(max = 2000)
    @Column(length = 2000)
    private String listingDescription;

    @Size(max = 2000)
    @Column(length = 2000)
    private String personalNotes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "added_by_id")
    private User addedBy;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    /**
     * Net profit = soldPrice - purchasePrice - shippingCost - platformFee - refurbCost.
     * Returns null if the item has not sold yet.
     */
    @Transient
    public BigDecimal getNetProfit() {
        if (soldPrice == null) {
            return null;
        }
        BigDecimal profit = soldPrice;
        if (purchasePrice != null) profit = profit.subtract(purchasePrice);
        if (shippingCost != null)  profit = profit.subtract(shippingCost);
        if (platformFee != null)   profit = profit.subtract(platformFee);
        if (refurbCost != null)    profit = profit.subtract(refurbCost);
        return profit;
    }

    /**
     * Return on investment as a percentage of total cost. Null if not sold or cost is zero.
     */
    @Transient
    public BigDecimal getRoiPercent() {
        BigDecimal profit = getNetProfit();
        if (profit == null) {
            return null;
        }
        BigDecimal cost = BigDecimal.ZERO;
        if (purchasePrice != null) cost = cost.add(purchasePrice);
        if (shippingCost != null)  cost = cost.add(shippingCost);
        if (refurbCost != null)    cost = cost.add(refurbCost);
        if (cost.compareTo(BigDecimal.ZERO) == 0) {
            return null;
        }
        return profit.multiply(BigDecimal.valueOf(100))
            .divide(cost, 0, java.math.RoundingMode.HALF_UP);
    }

    public Long getId()                                  { return id; }
    public void setId(Long id)                           { this.id = id; }
    public String getTitle()                             { return title; }
    public void setTitle(String title)                   { this.title = title; }
    public String getBrand()                             { return brand; }
    public void setBrand(String brand)                   { this.brand = brand; }
    public String getSize()                              { return size; }
    public void setSize(String size)                     { this.size = size; }
    public String getColorway()                          { return colorway; }
    public void setColorway(String colorway)             { this.colorway = colorway; }
    public ItemCategory getCategory()                    { return category; }
    public void setCategory(ItemCategory category)       { this.category = category; }
    public FlipStatus getStatus()                        { return status; }
    public void setStatus(FlipStatus status)             { this.status = status; }
    public ItemCondition getCondition()                  { return condition; }
    public void setCondition(ItemCondition condition)    { this.condition = condition; }
    public SourceType getSourceType()                    { return sourceType; }
    public void setSourceType(SourceType sourceType)     { this.sourceType = sourceType; }
    public Marketplace getMarketplace()                  { return marketplace; }
    public void setMarketplace(Marketplace marketplace)  { this.marketplace = marketplace; }
    public String getSourceLocation()                    { return sourceLocation; }
    public void setSourceLocation(String s)              { this.sourceLocation = s; }
    public BigDecimal getPurchasePrice()                 { return purchasePrice; }
    public void setPurchasePrice(BigDecimal p)           { this.purchasePrice = p; }
    public BigDecimal getListingPrice()                  { return listingPrice; }
    public void setListingPrice(BigDecimal p)            { this.listingPrice = p; }
    public BigDecimal getSoldPrice()                     { return soldPrice; }
    public void setSoldPrice(BigDecimal p)               { this.soldPrice = p; }
    public BigDecimal getShippingCost()                  { return shippingCost; }
    public void setShippingCost(BigDecimal p)            { this.shippingCost = p; }
    public BigDecimal getPlatformFee()                   { return platformFee; }
    public void setPlatformFee(BigDecimal p)             { this.platformFee = p; }
    public BigDecimal getRefurbCost()                    { return refurbCost; }
    public void setRefurbCost(BigDecimal p)              { this.refurbCost = p; }
    public Integer getViews()                            { return views; }
    public void setViews(Integer views)                  { this.views = views; }
    public Integer getLikes()                            { return likes; }
    public void setLikes(Integer likes)                  { this.likes = likes; }
    public Integer getOffersReceived()                   { return offersReceived; }
    public void setOffersReceived(Integer o)             { this.offersReceived = o; }
    public Integer getFlipRating()                       { return flipRating; }
    public void setFlipRating(Integer flipRating)        { this.flipRating = flipRating; }
    public Integer getDemandScore()                      { return demandScore; }
    public void setDemandScore(Integer demandScore)      { this.demandScore = demandScore; }
    public Integer getConditionScore()                   { return conditionScore; }
    public void setConditionScore(Integer c)             { this.conditionScore = c; }
    public Integer getPhotoQuality()                     { return photoQuality; }
    public void setPhotoQuality(Integer photoQuality)    { this.photoQuality = photoQuality; }
    public boolean isStaplePiece()                       { return staplePiece; }
    public void setStaplePiece(boolean staplePiece)      { this.staplePiece = staplePiece; }
    public boolean isAuthenticated()                     { return authenticated; }
    public void setAuthenticated(boolean authenticated)  { this.authenticated = authenticated; }
    public boolean isBundleDeal()                        { return bundleDeal; }
    public void setBundleDeal(boolean bundleDeal)        { this.bundleDeal = bundleDeal; }
    public boolean isCrossListed()                       { return crossListed; }
    public void setCrossListed(boolean crossListed)      { this.crossListed = crossListed; }
    public LocalDate getSourcedDate()                    { return sourcedDate; }
    public void setSourcedDate(LocalDate d)              { this.sourcedDate = d; }
    public LocalDate getListedDate()                     { return listedDate; }
    public void setListedDate(LocalDate d)               { this.listedDate = d; }
    public LocalDate getSoldDate()                       { return soldDate; }
    public void setSoldDate(LocalDate d)                 { this.soldDate = d; }
    public String getMoodTags()                          { return moodTags; }
    public void setMoodTags(String moodTags)             { this.moodTags = moodTags; }
    public String getBuyerHandle()                       { return buyerHandle; }
    public void setBuyerHandle(String buyerHandle)       { this.buyerHandle = buyerHandle; }
    public String getFlawNotes()                         { return flawNotes; }
    public void setFlawNotes(String flawNotes)           { this.flawNotes = flawNotes; }
    public String getListingDescription()                { return listingDescription; }
    public void setListingDescription(String l)          { this.listingDescription = l; }
    public String getPersonalNotes()                     { return personalNotes; }
    public void setPersonalNotes(String p)               { this.personalNotes = p; }
    public User getAddedBy()                             { return addedBy; }
    public void setAddedBy(User addedBy)                 { this.addedBy = addedBy; }
    public LocalDateTime getCreatedAt()                  { return createdAt; }
    public void setCreatedAt(LocalDateTime t)            { this.createdAt = t; }
    public LocalDateTime getUpdatedAt()                  { return updatedAt; }
    public void setUpdatedAt(LocalDateTime t)            { this.updatedAt = t; }
}
