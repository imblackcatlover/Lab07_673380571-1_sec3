package com.example.lab7_6733805711_sec3.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.lab7_6733805711_sec3.model.Game;
import com.example.lab7_6733805711_sec3.repository.GameRepository;
import com.example.lab7_6733805711_sec3.strategy.DiscountContext;

@Service
public class GameService {

    private final GameRepository gameRepository;
    private final DiscountContext discountContext;

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
        this.discountContext = new DiscountContext();
    }

    public List<Game> getAllGames() {

        List<Game> games = new ArrayList<>();
        gameRepository.findAll().forEach(games::add);

        for (Game game : games) {
            calculateFinalPrice(game);
        }

        return games;
    }

    public Game getGameById(Long id) {
        Game game = gameRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Game not found"));

        calculateFinalPrice(game);

        return game;
    }

    public Game saveGame(Game game) {

        if (game.getDiscountType() == null ||
                game.getDiscountType().isBlank()) {
            game.setDiscountType("NONE");
        }

        Game savedGame = gameRepository.save(game);

        calculateFinalPrice(savedGame);

        return savedGame;
    }

    public void deleteGame(Long id) {
        Game game = gameRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Game not found"));

        gameRepository.delete(game);
    }

    private void calculateFinalPrice(Game game) {

        if (game.getPrice() != null) {

            double finalPrice = discountContext.calculatePrice(
                    game.getPrice(),
                    game.getDiscountType()
            );

            game.setFinalPrice(finalPrice);
        }
    }
}
