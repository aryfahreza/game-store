package com.ary.game.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ary.game.model.Game;

public interface GameRepository extends JpaRepository<Game, Long> {
	
	@Query(value = "SELECT * FROM games WHERE stock > 0", nativeQuery = true)
	List<Game> findAvailableGames();
	
}