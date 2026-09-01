package com.iclass.video.repository;

import com.iclass.video.entity.AreaAdvertisement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AreaAdvertisementRepository extends JpaRepository<AreaAdvertisement, Integer> {
    @Query("SELECT aa FROM AreaAdvertisement aa " +
            "JOIN FETCH aa.advertisement adv " +
            "WHERE aa.area.id = :areaId " +
            "ORDER BY aa.orden ASC")
    List<AreaAdvertisement> findByAreaWithAdvertisements(@Param("areaId") Integer areaId);

    boolean existsByAdvertisement_IdAndArea_Id(Integer advertisementId, Integer areaId);
    
    @Modifying
    @Query("DELETE FROM AreaAdvertisement aa WHERE aa.area.id = :areaId")
    void deleteByAreaId(@Param("areaId") Integer areaId);

    @Query("SELECT aa FROM AreaAdvertisement aa " +
            "JOIN FETCH aa.advertisement adv " +
            "WHERE aa.area.id = :areaId " +
            "AND adv.isActive = true " +
            "AND (aa.startDate IS NULL OR aa.startDate <= CURRENT_DATE) " +
            "AND (aa.endDate IS NULL OR aa.endDate >= CURRENT_DATE) " +
            "ORDER BY aa.orden ASC")
    List<AreaAdvertisement> findVigentesByAreaId(@Param("areaId") Integer areaId);

    @Query("SELECT aa FROM AreaAdvertisement aa " +
            "JOIN FETCH aa.advertisement adv " +
            "JOIN FETCH aa.area a " +
            "WHERE a.branch.id = :branchId ")
    List<AreaAdvertisement> findCurrentByBranchId(@Param("branchId") Integer branchId);
}
