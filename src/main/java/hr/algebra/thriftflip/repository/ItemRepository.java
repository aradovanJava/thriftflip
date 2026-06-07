package hr.algebra.thriftflip.repository;

import hr.algebra.thriftflip.entity.Item;
import hr.algebra.thriftflip.enums.FlipStatus;
import hr.algebra.thriftflip.enums.ItemCategory;
import hr.algebra.thriftflip.enums.Marketplace;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ItemRepository extends JpaRepository<Item, Long> {

    @Query("""
        SELECT i FROM Item i
        WHERE (:query IS NULL OR LOWER(i.title)    LIKE LOWER(CONCAT('%', :query, '%'))
                              OR LOWER(i.brand)    LIKE LOWER(CONCAT('%', :query, '%'))
                              OR LOWER(i.colorway) LIKE LOWER(CONCAT('%', :query, '%')))
          AND (:category IS NULL OR i.category = :category)
          AND (:marketplace IS NULL OR i.marketplace = :marketplace)
          AND (:status IS NULL OR i.status = :status)
          AND (:staplesOnly = false OR i.staplePiece = true)
        ORDER BY i.status ASC, i.flipRating DESC NULLS LAST, i.title ASC
        """)
    List<Item> search(
        @Param("query") String query,
        @Param("category") ItemCategory category,
        @Param("marketplace") Marketplace marketplace,
        @Param("status") FlipStatus status,
        @Param("staplesOnly") boolean staplesOnly
    );

    List<Item> findAllByOrderByStatusAscFlipRatingDescTitleAsc();
}
