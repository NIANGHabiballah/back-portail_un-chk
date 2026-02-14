package com.unchk.back_portail_un_chk.repositories;

import com.unchk.back_portail_un_chk.models.Annonce;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AnnonceRepository extends JpaRepository<Annonce, Long> {
}
