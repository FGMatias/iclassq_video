package com.iclass.video.repository;

import com.iclass.video.entity.Advertisement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdvertisementRepository extends JpaRepository<Advertisement, Integer> {
    List<Advertisement> findByCompany_Id(Integer companyId);
    boolean existsByIdAndCompany_Id(Integer id, Integer companyId);
}
