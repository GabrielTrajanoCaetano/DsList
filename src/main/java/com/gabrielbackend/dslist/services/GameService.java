package com.gabrielbackend.dslist.services;

import com.gabrielbackend.dslist.dto.GameDto;
import com.gabrielbackend.dslist.dto.GameDtoRequest;
import com.gabrielbackend.dslist.dto.GameMinDto;
import com.gabrielbackend.dslist.entities.Belonging;
import com.gabrielbackend.dslist.entities.Game;
import com.gabrielbackend.dslist.entities.GameList;
import com.gabrielbackend.dslist.projections.GameMinProjection;
import com.gabrielbackend.dslist.repositories.BelongingRepository;
import com.gabrielbackend.dslist.repositories.GameListRepository;
import com.gabrielbackend.dslist.repositories.GameRepository;
import org.hibernate.ObjectNotFoundException;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

import static java.util.Objects.isNull;

@Service
public class GameService {

    @Autowired
    private GameRepository gameRepository;

    @Autowired
    private BelongingRepository belongingRepository;

    @Autowired
    private GameListRepository gameListRepository;

    @Transactional(readOnly = false)
    public GameDto createGame(GameDtoRequest request){
        Game game = new Game();
        BeanUtils.copyProperties(request, game);
        Game save = gameRepository.save(game);
        GameDto gameDto = new GameDto();
        BeanUtils.copyProperties(save, gameDto);

        GameList gameList = gameListRepository.findById(request.getGameListId())
                .orElseThrow(() -> new NoSuchElementException("Não encontrado"));

        int position = belongingRepository.countByIdGameList(gameList);

        Belonging belonging = new Belonging(game, gameList, position);
        belongingRepository.save(belonging);

        return gameDto;
    }

    @Transactional(readOnly = true)
    public GameDto findById(Long id) {
        Game result = gameRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Game not found"));

        GameDto gameDto = new GameDto();
        BeanUtils.copyProperties(result, gameDto);

        return gameDto;
    }
    @Transactional(readOnly = true)
    public List<GameMinDto> findAll(){
        List<Game> result = gameRepository.findAll();
        return result.stream().map(x -> new GameMinDto(x)).toList();
    }

    @Transactional(readOnly = true)
    public List<GameMinDto> findByList(Long list){
        List<GameMinProjection> games = gameRepository.searchByList(list);
        return games.stream().map(GameMinDto::new).toList();
    }


}
