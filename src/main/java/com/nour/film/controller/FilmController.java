package com.nour.film.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.nour.film.entities.Film;
import com.nour.film.service.FilmService;

@Controller
public class FilmController {
@Autowired
FilmService filmService;
 @RequestMapping("/ListeFilm")
public String ListeFilms(ModelMap modelMap)
{
List<Film> films = filmService.getAllFilm();
modelMap.addAttribute("films", films);
return "ListeFilms";
}
 @RequestMapping("/showCreate")
public String showCreate()
{
return "createProduit";
}
@RequestMapping("/saveFilm")
public String saveProduit(@ModelAttribute("produit") Film f,
@RequestParam("date") String date,
ModelMap modelMap) throws ParseException
{

 SimpleDateFormat dateformat = new SimpleDateFormat("yyyy-MM-dd");
 Date dateCreation = dateformat.parse(String.valueOf(date));
f.setDateSortie(dateCreation);

Film saveProduit = filmService.saveProduit(f);
String msg ="produit enregistré avec Id "+saveProduit.getIdFilm();
modelMap.addAttribute("msg", msg);
return "createProduit";

}
@RequestMapping("/supprimerProduit")
public String supprimerProduit(@RequestParam("id") Long id,
 ModelMap modelMap)
{
filmService.deleteProduitById(id);
List<Film> fls = filmService.getAllProduits();
modelMap.addAttribute("produits", fls);
return "listeProduits";
}

 @RequestMapping("/modifierProduit")
public String editerProduit(@RequestParam("id") Long id,
 ModelMap modelMap)
{
Film f= filmService.getProduit(id);
modelMap.addAttribute("produit", f);
return "editerProduit";
}
@RequestMapping("/updateProduit")
public String updateProduit(@ModelAttribute("film") Film
produit, @RequestParam("date") String date,
 ModelMap modelMap) throws ParseException
{
//conversion de la date
 SimpleDateFormat dateformat = new SimpleDateFormat("yyyy-MM-dd");
 Date dateCreation = dateformat.parse(String.valueOf(date));
 produit.setDateSortie(dateCreation);

 filmService.updateProduit(produit);
 List<Film> prods = filmService.getAllProduits();
 modelMap.addAttribute("produits", prods);
return "listeProduits";
}

}
