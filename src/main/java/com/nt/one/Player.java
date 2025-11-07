package com.nt.one;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name="Cricket_Players")
public class Player 
{
	@Id
	@Column(name="Player_Id")
	private int id;
	@Column(name="Player_name")
	private String name;
	@Column(name="Player_Score")
	private int score;
	@Column(name="Player_age")
	private int age;
	
}
