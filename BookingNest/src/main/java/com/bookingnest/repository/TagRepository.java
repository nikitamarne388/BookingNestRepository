package com.bookingnest.repository;

import com.bookingnest.entity.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

@Repository
public interface TagRepository extends JpaRepository<Tag, Long> {


    /** Update : is the name already taken and does not belong to the same id (case-insensitive) */
    Boolean existsByNameAndIdNot(String name, Long id);

    /** Update : is the slug already taken and does not belong to the same id (case-insensitive) */
    Boolean existsBySlugAndIdNot(String slug, Long id);

    /** Create : is the name already taken (case-insensitive) */
    Boolean existsByNameIgnoreCase(String name);

    /** Create : is the slug already taken (case-insensitive) */
    Boolean existsBySlugIgnoreCase(String slug);

    @Query("select t from Tag t  " +
            "where (cast(:q as string) is null or lower(t.name) like lower(concat('%', cast(:q as string), '%')))")
    Page<Tag> searchTags(@Param("q") String q, Pageable pageable);
}
