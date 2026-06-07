package hr.algebra.thriftflip.config;

import hr.algebra.thriftflip.entity.Item;
import hr.algebra.thriftflip.entity.User;
import hr.algebra.thriftflip.enums.FlipStatus;
import hr.algebra.thriftflip.enums.ItemCategory;
import hr.algebra.thriftflip.enums.ItemCondition;
import hr.algebra.thriftflip.enums.Marketplace;
import hr.algebra.thriftflip.enums.Role;
import hr.algebra.thriftflip.enums.SourceType;
import hr.algebra.thriftflip.repository.ItemRepository;
import hr.algebra.thriftflip.repository.UserRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class DataInitializer implements ApplicationRunner {

    private final UserRepository userRepository;
    private final ItemRepository itemRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(
        UserRepository userRepository,
        ItemRepository itemRepository,
        PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.itemRepository = itemRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (userRepository.count() > 0) return;

        User admin = new User();
        admin.setUsername("admin");
        admin.setEmail("admin@thriftflip.hr");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setRole(Role.ADMIN);
        admin = userRepository.save(admin);

        User user = new User();
        user.setUsername("user");
        user.setEmail("user@thriftflip.hr");
        user.setPassword(passwordEncoder.encode("user123"));
        user.setRole(Role.USER);
        userRepository.save(user);

        Item i1 = base("Vintage Carhartt Detroit Jacket", "Carhartt", "L", "Faded Brown Duck Canvas",
            ItemCategory.WORKWEAR, FlipStatus.SOLD, ItemCondition.WELL_LOVED, admin);
        i1.setSourceType(SourceType.CHARITY_SHOP);
        i1.setMarketplace(Marketplace.DEPOP);
        i1.setSourceLocation("Oxfam, Camden");
        i1.setPurchasePrice(new BigDecimal("8.00"));
        i1.setListingPrice(new BigDecimal("65.00"));
        i1.setSoldPrice(new BigDecimal("58.00"));
        i1.setShippingCost(new BigDecimal("4.50"));
        i1.setPlatformFee(new BigDecimal("5.80"));
        i1.setRefurbCost(new BigDecimal("2.00"));
        i1.setViews(1240); i1.setLikes(87); i1.setOffersReceived(5);
        i1.setFlipRating(5); i1.setDemandScore(9); i1.setConditionScore(6); i1.setPhotoQuality(9);
        i1.setStaplePiece(true); i1.setAuthenticated(true); i1.setCrossListed(true);
        i1.setSourcedDate(LocalDate.of(2026, 1, 12));
        i1.setListedDate(LocalDate.of(2026, 1, 14));
        i1.setSoldDate(LocalDate.of(2026, 1, 22));
        i1.setMoodTags("Gorpcore, workwear revival, the holy grail flip");
        i1.setBuyerHandle("@vintage_vera");
        i1.setFlawNotes("Light fraying on left cuff, small paint speck on hem (adds character).");
        i1.setListingDescription("Genuine vintage Carhartt Detroit jacket in the iconic brown duck canvas. Broken-in perfectly. Gorpcore essential.");
        i1.setPersonalNotes("Best flip of the month. £8 to £58, 7x return. Carhartt always sells fast.");
        itemRepository.save(i1);

        Item i2 = base("Levi's 501 Big E Selvedge", "Levi's", "W32 L34", "Dark Indigo Wash",
            ItemCategory.DENIM, FlipStatus.LISTED, ItemCondition.EXCELLENT, admin);
        i2.setSourceType(SourceType.CAR_BOOT_SALE);
        i2.setMarketplace(Marketplace.GRAILED);
        i2.setSourceLocation("Brick Lane car boot");
        i2.setPurchasePrice(new BigDecimal("12.00"));
        i2.setListingPrice(new BigDecimal("180.00"));
        i2.setViews(640); i2.setLikes(54); i2.setOffersReceived(3);
        i2.setFlipRating(5); i2.setDemandScore(10); i2.setConditionScore(8); i2.setPhotoQuality(8);
        i2.setStaplePiece(true); i2.setAuthenticated(true); i2.setCrossListed(true);
        i2.setSourcedDate(LocalDate.of(2026, 2, 2));
        i2.setListedDate(LocalDate.of(2026, 2, 5));
        i2.setMoodTags("Selvedge nerd bait, denim heads only, big E hype");
        i2.setFlawNotes("No major flaws. Selvedge intact, redline visible.");
        i2.setListingDescription("Pre-1971 Big E Levi's 501 with selvedge. A genuine collector grail. Measurements in photos.");
        i2.setPersonalNotes("Big E = pre-1971. Authenticated via the capital E on the red tab. Holding firm at 180.");
        itemRepository.save(i2);

        Item i3 = base("Nike Air Max 90 OG Infrared", "Nike", "UK 9", "White / Infrared",
            ItemCategory.SNEAKERS, FlipStatus.OFFER_PENDING, ItemCondition.LIKE_NEW, admin);
        i3.setSourceType(SourceType.ONLINE_BULK);
        i3.setMarketplace(Marketplace.EBAY);
        i3.setSourceLocation("eBay bulk lot");
        i3.setPurchasePrice(new BigDecimal("35.00"));
        i3.setListingPrice(new BigDecimal("110.00"));
        i3.setShippingCost(new BigDecimal("6.00"));
        i3.setViews(2100); i3.setLikes(160); i3.setOffersReceived(12);
        i3.setFlipRating(4); i3.setDemandScore(9); i3.setConditionScore(9); i3.setPhotoQuality(7);
        i3.setAuthenticated(true); i3.setCrossListed(true);
        i3.setSourcedDate(LocalDate.of(2026, 3, 1));
        i3.setListedDate(LocalDate.of(2026, 3, 3));
        i3.setMoodTags("Sneakerhead bait, OG colourway, retro runner");
        i3.setFlawNotes("Minimal sole wear, no yellowing. Original box included.");
        i3.setListingDescription("OG Infrared Air Max 90, deadstock-adjacent condition. Box included. UK9.");
        i3.setPersonalNotes("12 offers in already. Holding for closer to 100. Sneakers move fast on eBay.");
        itemRepository.save(i3);

        Item i4 = base("Ralph Lauren Knit Quarter-Zip", "Polo Ralph Lauren", "M", "Cream Cable Knit",
            ItemCategory.KNITWEAR, FlipStatus.SOLD, ItemCondition.GOOD, admin);
        i4.setSourceType(SourceType.THRIFT_STORE);
        i4.setMarketplace(Marketplace.VINTED);
        i4.setSourceLocation("British Heart Foundation");
        i4.setPurchasePrice(new BigDecimal("5.00"));
        i4.setListingPrice(new BigDecimal("38.00"));
        i4.setSoldPrice(new BigDecimal("34.00"));
        i4.setShippingCost(new BigDecimal("3.20"));
        i4.setPlatformFee(BigDecimal.ZERO);
        i4.setViews(420); i4.setLikes(31); i4.setOffersReceived(2);
        i4.setFlipRating(4); i4.setDemandScore(7); i4.setConditionScore(7); i4.setPhotoQuality(8);
        i4.setStaplePiece(true);
        i4.setSourcedDate(LocalDate.of(2026, 2, 18));
        i4.setListedDate(LocalDate.of(2026, 2, 20));
        i4.setSoldDate(LocalDate.of(2026, 3, 4));
        i4.setMoodTags("Old money aesthetic, preppy, cottagecore adjacent");
        i4.setBuyerHandle("@prep_thrifts");
        i4.setFlawNotes("Tiny pull near the hem, barely visible.");
        i4.setListingDescription("Classic Polo Ralph Lauren cable knit quarter-zip in cream. Old money staple.");
        i4.setPersonalNotes("Vinted takes no seller fee, so margins are cleaner here. RL knitwear is reliable.");
        itemRepository.save(i4);

        Item i5 = base("Y2K Baby Tee Von Dutch", "Von Dutch", "S", "Pink / Trucker Print",
            ItemCategory.Y2K, FlipStatus.LISTED, ItemCondition.GOOD, admin);
        i5.setSourceType(SourceType.WHOLESALE_KILO);
        i5.setMarketplace(Marketplace.DEPOP);
        i5.setSourceLocation("Kilo sale, Manchester");
        i5.setPurchasePrice(new BigDecimal("3.50"));
        i5.setListingPrice(new BigDecimal("28.00"));
        i5.setViews(890); i5.setLikes(72); i5.setOffersReceived(4);
        i5.setFlipRating(4); i5.setDemandScore(8); i5.setConditionScore(7); i5.setPhotoQuality(9);
        i5.setCrossListed(true);
        i5.setSourcedDate(LocalDate.of(2026, 3, 10));
        i5.setListedDate(LocalDate.of(2026, 3, 12));
        i5.setMoodTags("Y2K revival, mob wife, 2000s nostalgia, McBling");
        i5.setFlawNotes("Slight print cracking — authentic to the era.");
        i5.setListingDescription("Authentic Y2K Von Dutch baby tee in pink. Peak 2000s It-girl energy. Size S.");
        i5.setPersonalNotes("Kilo sales are gold for Y2K. £3.50 cost, Depop buyers love the brand.");
        itemRepository.save(i5);

        Item i6 = base("The North Face Nuptse 700 Puffer", "The North Face", "L", "Black",
            ItemCategory.OUTERWEAR, FlipStatus.CLEANING, ItemCondition.EXCELLENT, admin);
        i6.setSourceType(SourceType.ESTATE_SALE);
        i6.setMarketplace(Marketplace.VINTED);
        i6.setSourceLocation("Estate sale, Leeds");
        i6.setPurchasePrice(new BigDecimal("20.00"));
        i6.setListingPrice(new BigDecimal("120.00"));
        i6.setRefurbCost(new BigDecimal("8.00"));
        i6.setFlipRating(5); i6.setDemandScore(9); i6.setConditionScore(9); i6.setPhotoQuality(0 + 7);
        i6.setStaplePiece(true); i6.setAuthenticated(true);
        i6.setSourcedDate(LocalDate.of(2026, 3, 20));
        i6.setMoodTags("Gorpcore, winter flip, puffer szn");
        i6.setFlawNotes("Needs a down-safe wash, no rips, all baffles intact.");
        i6.setListingDescription("TNF Nuptse 700-fill puffer in black. The gorpcore winter staple. Freshly cleaned.");
        i6.setPersonalNotes("Specialist down wash before listing. Nuptse always commands a premium in winter.");
        itemRepository.save(i6);

        Item i7 = base("Vintage Band Tee — Nirvana 1992", "Unknown", "XL", "Black / In Utero Tour",
            ItemCategory.BAND_MERCH, FlipStatus.SOURCED, ItemCondition.WELL_LOVED, admin);
        i7.setSourceType(SourceType.FLEA_MARKET);
        i7.setMarketplace(Marketplace.GRAILED);
        i7.setSourceLocation("Portobello flea market");
        i7.setPurchasePrice(new BigDecimal("15.00"));
        i7.setListingPrice(new BigDecimal("220.00"));
        i7.setFlipRating(5); i7.setDemandScore(10); i7.setConditionScore(5); i7.setPhotoQuality(6);
        i7.setStaplePiece(true);
        i7.setSourcedDate(LocalDate.of(2026, 3, 25));
        i7.setMoodTags("Grunge, vintage band merch, single stitch grail");
        i7.setFlawNotes("Faded print, single-stitch hem confirms era. Small hole near collar.");
        i7.setListingDescription("Authentic 1992 Nirvana tour tee, single-stitch. Faded to perfection. Collector piece.");
        i7.setPersonalNotes("Single-stitch = pre-2000s. Need to authenticate the tag before listing. Could be the biggest flip yet.");
        itemRepository.save(i7);

        Item i8 = base("Coach Leather Shoulder Bag", "Coach", "OS", "Tan Leather",
            ItemCategory.BAGS, FlipStatus.SOLD, ItemCondition.GOOD, admin);
        i8.setSourceType(SourceType.CHARITY_SHOP);
        i8.setMarketplace(Marketplace.VINTED);
        i8.setSourceLocation("Sue Ryder, Bristol");
        i8.setPurchasePrice(new BigDecimal("6.00"));
        i8.setListingPrice(new BigDecimal("55.00"));
        i8.setSoldPrice(new BigDecimal("48.00"));
        i8.setShippingCost(new BigDecimal("4.00"));
        i8.setPlatformFee(BigDecimal.ZERO);
        i8.setRefurbCost(new BigDecimal("3.50"));
        i8.setViews(710); i8.setLikes(63); i8.setOffersReceived(6);
        i8.setFlipRating(5); i8.setDemandScore(8); i8.setConditionScore(7); i8.setPhotoQuality(9);
        i8.setAuthenticated(true);
        i8.setSourcedDate(LocalDate.of(2026, 2, 8));
        i8.setListedDate(LocalDate.of(2026, 2, 11));
        i8.setSoldDate(LocalDate.of(2026, 2, 19));
        i8.setMoodTags("Old money, vintage designer, leather goods");
        i8.setBuyerHandle("@thrifted_luxe");
        i8.setFlawNotes("Patina on the leather (desirable), serial number present and verified.");
        i8.setListingDescription("Genuine vintage Coach tan leather shoulder bag. Serial verified. Beautiful patina.");
        i8.setPersonalNotes("Leather conditioner brought it back to life. Coach serials are easy to authenticate.");
        itemRepository.save(i8);

        Item i9 = base("Adidas Originals Track Jacket", "Adidas", "M", "Navy / Three Stripes",
            ItemCategory.SPORTSWEAR, FlipStatus.RETURNED, ItemCondition.GOOD, admin);
        i9.setSourceType(SourceType.THRIFT_STORE);
        i9.setMarketplace(Marketplace.DEPOP);
        i9.setSourceLocation("Cancer Research UK");
        i9.setPurchasePrice(new BigDecimal("4.00"));
        i9.setListingPrice(new BigDecimal("32.00"));
        i9.setSoldPrice(new BigDecimal("28.00"));
        i9.setShippingCost(new BigDecimal("3.50"));
        i9.setPlatformFee(new BigDecimal("2.80"));
        i9.setViews(360); i9.setLikes(22); i9.setOffersReceived(1);
        i9.setFlipRating(2); i9.setDemandScore(6); i9.setConditionScore(6); i9.setPhotoQuality(7);
        i9.setSourcedDate(LocalDate.of(2026, 1, 28));
        i9.setListedDate(LocalDate.of(2026, 1, 30));
        i9.setSoldDate(LocalDate.of(2026, 2, 6));
        i9.setMoodTags("Blokecore, terrace, sporty");
        i9.setBuyerHandle("@retro_kits");
        i9.setFlawNotes("Buyer claimed sizing issue and returned. Relisting needed.");
        i9.setListingDescription("Vintage Adidas Originals track jacket in navy. Blokecore essential.");
        i9.setPersonalNotes("First return of the year. Buyer said it ran small. Lesson: measure flat and post the numbers.");
        itemRepository.save(i9);

        Item i10 = base("Stussy Graphic Hoodie", "Stussy", "L", "Grey / World Tour",
            ItemCategory.OUTERWEAR, FlipStatus.KEPT, ItemCondition.EXCELLENT, admin);
        i10.setSourceType(SourceType.WHOLESALE_KILO);
        i10.setMarketplace(Marketplace.DEPOP);
        i10.setSourceLocation("Kilo sale, London");
        i10.setPurchasePrice(new BigDecimal("7.00"));
        i10.setListingPrice(new BigDecimal("45.00"));
        i10.setFlipRating(5); i10.setDemandScore(8); i10.setConditionScore(9); i10.setPhotoQuality(8);
        i10.setStaplePiece(true);
        i10.setSourcedDate(LocalDate.of(2026, 3, 14));
        i10.setMoodTags("Streetwear, skate, kept for the personal fit pics");
        i10.setFlawNotes("Pristine. Honestly too good to sell.");
        i10.setListingDescription("Stussy World Tour hoodie in grey. A streetwear classic.");
        i10.setPersonalNotes("Was going to flip it but it fits too well. Tax write-off as 'market research'. Keeping.");
        itemRepository.save(i10);
    }

    private Item base(
        String title, String brand, String size, String colorway,
        ItemCategory category, FlipStatus status, ItemCondition condition, User addedBy
    ) {
        Item i = new Item();
        i.setTitle(title);
        i.setBrand(brand);
        i.setSize(size);
        i.setColorway(colorway);
        i.setCategory(category);
        i.setStatus(status);
        i.setCondition(condition);
        i.setAddedBy(addedBy);
        return i;
    }
}
