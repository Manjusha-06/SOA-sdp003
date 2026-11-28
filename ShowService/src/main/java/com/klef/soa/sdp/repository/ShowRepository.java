package com.klef.soa.sdp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.klef.soa.sdp.entity.Shows;

import jakarta.persistence.LockModeType;

public interface ShowRepository extends JpaRepository<Shows, Long> {

    List<Shows> findByScreenId(Long screenId);

    List<Shows> findByMovieId(Long movieId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM Shows s WHERE s.showId = :showId")
    Optional<Shows> findByIdForUpdate(@Param("showId") Long showId);
}