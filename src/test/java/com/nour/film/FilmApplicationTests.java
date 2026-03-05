package com.nour.film;
import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import com.nour.film.entities.Film;
import com.nour.film.repos.FilmRepository;

import jakarta.transaction.Transactional;





@SpringBootTest
class FilmApplicationTests {
	@Autowired
	private FilmRepository filmRepository;
	

	@Test
	
	
	public void testCreateFilm() {
	    Film f = new Film("Inception", 160000000.0, new Date());
	    filmRepository.save(f);
	}
	@Test
	
	public void testFindFilm() {
	    Film f = filmRepository.findById(11L).get();
	    System.out.println(f);
	}
@Test
	
	public void testUpdateProduit()
	{
	Film f = filmRepository.findById(11L).get();
	f.setBudget(2000.0);
	filmRepository.save(f);
	
	System.out.println(f);
	}
@Test
public void testDeleteProduit()
{
	filmRepository.deleteById(10L);
}
@Test
public void testFindAllProduits()
{
	List<Film> prods = filmRepository.findAll();
	
	for (Film p:prods)
		 System.out.println(p);
}
	

	

	
	

}

