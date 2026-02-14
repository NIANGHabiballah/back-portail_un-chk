package com.unchk.back_portail_un_chk.repositories;

import com.unchk.back_portail_un_chk.models.Devoir;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DevoirRepository extends JpaRepository<Devoir, Long> {
    List<Devoir> findByEtudiantId(Long etudiantId);
}
