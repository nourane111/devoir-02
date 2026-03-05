package com.nour.film.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nour.film.entities.Film;
import com.nour.film.repos.FilmRepository;
 
@Service
public class FilmServiceImpl implements FilmService{
	@Autowired
	FilmRepository filmRepository;

	@Override
	public Film saveProduit(Film f) {
		return filmRepository.save(f);
	}

	@Override
	public Film updateProduit(Film f) {
		return filmRepository.save(f);
		
	}

	@Override
	public void deleteProduit(Film f) {
		filmRepository.delete(f);
		
	}

	@Override
	public void deleteProduitById(Long id) {
		filmRepository.deleteById(id);
	}

	@Override
	public Film getProduit(Long id) {
		return filmRepository.findById(id).get();
	}

	@Override
	public List<Film> getAllProduits() {
		return filmRepository.findAll();
	}
	@Override
	public Page<Filmt> getAllProduitsParPage(int page, int size) {
	return produitRepository.findAll(PageRequest.of(page, size));
	}
	

}
