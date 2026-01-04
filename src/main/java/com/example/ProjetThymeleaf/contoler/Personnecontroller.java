package com.example.ProjetThymeleaf.contoler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.ProjetThymeleaf.model.Personne;
import com.example.ProjetThymeleaf.service.servicePersonne;
@Controller
public class Personnecontroller {
	@Autowired
	private servicePersonne personneService ;
	
	
	@GetMapping("/personList")
	public String listPersonne (Model model) {
		model.addAttribute("personne",personneService.findAll());
		return "ListPerson";
	}
	
	@GetMapping("/addperson")
	public String showForm (Model model) {
		model.addAttribute("personne",new Personne());
		return "addPerson";
	}
	//@GetMapping("/test")
	//public String testPage() {
	   // return "test";}

	
	@PostMapping ("/savePerson")
	// methode save est declencher quand le formulaire html 
	//est soumis en post vers url :/savePersonne 
	
	public String save(@ModelAttribute Personne personne) {
	//  spring creer un nouvelle objet  personne .
		//il remplit automatiquement les champs de cette objet personne avec les donner envoyer dans le formulaire 

	    personneService.save(personne);
	    return "redirect:/personList"; // Case-sensitive match
	}
	

}

