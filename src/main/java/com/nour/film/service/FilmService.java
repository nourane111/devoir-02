package com.nour.film.service;
import java.util.List;

import com.nour.film.entities.Film;



public interface FilmService {
	 Film saveProduit(Film f); 
	  Film updateProduit(Film f); 
	  void deleteProduit(Film f); 
	  void deleteProduitById(Long id); 
	  Film getProduit(Long id); 
	  List<Film> getAllProduits(); 

}
