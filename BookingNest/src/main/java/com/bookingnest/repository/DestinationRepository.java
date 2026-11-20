package com.bookingnest.repository;


import com.bookingnest.entity.Destination;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface DestinationRepository extends JpaRepository<Destination, Long> {

    boolean existsByNameIgnoreCase(String name);

    boolean existsBySlug(String slug);

    boolean existsByNameIgnoreCaseAndIdNot(String name, Long id);

    boolean existsBySlugAndIdNot(String slug, Long id);

    //search destination with pagination sorting and filtering

    @Query("select d from Destination d " +
            "where (:active is null or d.active = :active) " +
            "and (:popular is null or d.popular = :popular) " +
            "and (:countryCode is null or d.countryCode = :countryCode) " +
            "and (cast(:q as string) is null or lower(d.name) like lower(concat('%', cast(:q as string), '%')))")
    Page<Destination> searchDestination(@Param("active") Boolean active,
                                        @Param("popular") Boolean popular,
                                        @Param("countryCode") String countryCode,
                                        @Param("q") String q,
                                        Pageable pageable);

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("UPDATE Destination d set d.active = :active where d.id = :id")
    Integer updateDestinationIsActive(@Param("active") Boolean active,
                                          @Param("id") Long id);

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("update Destination d set d.popular = :popular where d.id = :id")
    Integer updateDestinationIsPopular(@Param("popular") Boolean popular, @Param("id") Long id);
}
