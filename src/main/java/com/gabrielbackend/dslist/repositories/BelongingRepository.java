package com.gabrielbackend.dslist.repositories;

import com.gabrielbackend.dslist.entities.Belonging;
import com.gabrielbackend.dslist.entities.BelongingPk;
import com.gabrielbackend.dslist.entities.GameList;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BelongingRepository extends JpaRepository<Belonging, BelongingPk> {
    int countByIdGameList(GameList gameList);
}
