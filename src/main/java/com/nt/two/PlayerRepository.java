package com.nt.two;

import org.springframework.data.repository.CrudRepository;

import com.nt.one.Player;

public interface PlayerRepository extends CrudRepository<Player, Integer>
{

}
