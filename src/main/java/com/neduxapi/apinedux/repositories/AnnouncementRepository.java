package com.neduxapi.apinedux.repositories;

import com.neduxapi.apinedux.controller.Announcement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnnouncementRepository extends JpaRepository<Announcement, Integer> {
    List<Announcement> findByClub_IdClubOrderByDatePublicationDesc(Integer idClub);
}
