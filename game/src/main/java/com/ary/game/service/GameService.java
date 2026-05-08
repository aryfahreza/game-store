package com.ary.game.service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.coyote.BadRequestException;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.ary.game.dto.GameDto;
import com.ary.game.exception.DataNotFoundException;
import com.ary.game.model.Game;
import com.ary.game.repository.GameRepository;

@Service
public class GameService {

    private final GameRepository gameRepository;

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public List<GameDto> getAllGames() {
        return gameRepository.findAvailableGames()
                .stream()
                .map(game -> new GameDto(
                        game.getId(),
                        game.getName(),
                        game.getPrice(),
                        game.getGenre(),
                		game.getStock(),
                		game.getDescription()
                ))
                .collect(Collectors.toList());
    }

    @Cacheable(value = "game", key = "#id")
    public GameDto getGameById(Long id) {
    	System.out.println("FETCHING FROM DB");

	    Game game = gameRepository.findById(id).orElseThrow(() -> new DataNotFoundException("Game not found"));

	    return new GameDto(
	            game.getId(),
	            game.getName(),
	            game.getPrice(),
	            game.getGenre(),
	            game.getStock(),
	            game.getDescription()
	    );
    }

    public Game createGame(Game game) {
        return gameRepository.save(game);
    }

    public Game updateGame(Long id, Game updated) {
        Optional<Game> gameDB = this.gameRepository.findById(id);
        if(!gameDB.isPresent()) {
        	throw new DataNotFoundException("Game not found");
        }

        Game game = gameDB.get();
        game.setName(updated.getName());
        game.setDescription(updated.getDescription());
        game.setPrice(updated.getPrice());
        game.setGenre(updated.getGenre());
        game.setStock(updated.getStock());

        return gameRepository.save(game);
    }

    public void deleteGame(Long id) {
        gameRepository.deleteById(id);
    }
}