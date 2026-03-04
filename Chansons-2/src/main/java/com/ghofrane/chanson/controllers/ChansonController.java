package com.ghofrane.chanson.controllers;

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
import com.ghofrane.chanson.entities.Chanson;
import com.ghofrane.chanson.service.ChansonService;

@Controller
public class ChansonController {

    @Autowired
    ChansonService chansonService;

    @RequestMapping("/showCreate")
    public String showCreate() {
        return "createChanson";
    }

    @RequestMapping("/saveChanson")
    public String saveChanson(@ModelAttribute("chanson") Chanson chanson,
                              @RequestParam("date") String date,
                              ModelMap modelMap) throws ParseException {
        SimpleDateFormat dateformat = new SimpleDateFormat("yyyy-MM-dd");
        Date DateSortie = dateformat.parse(String.valueOf(date));
        chanson.setDateSortie(DateSortie);

        Chanson savedChanson = chansonService.saveChanson(chanson);
        String msg = "Chanson enregistrée avec Id " + savedChanson.getIdChanson();
        modelMap.addAttribute("msg", msg);
        return "createChanson";
    }

    @RequestMapping("/ListeChansons")
    public String listeChansons(ModelMap modelMap) {
        List<Chanson> chansons = chansonService.getAllChansons();
        modelMap.addAttribute("chansons", chansons);
        return "listeChansons";
    }

    @RequestMapping("/supprimerChanson")
    public String supprimerChanson(@RequestParam("id") Long id,
                                   ModelMap modelMap) {
        chansonService.deleteChansonById(id);
        List<Chanson> chansons = chansonService.getAllChansons();
        modelMap.addAttribute("chansons", chansons);
        return "listeChansons";
    }

    @RequestMapping("/modifierChanson")
    public String editerChanson(@RequestParam("id") Long id, ModelMap modelMap) {
        Chanson c = chansonService.getChanson(id);
        modelMap.addAttribute("chanson", c);
        return "editerChanson";
    }

    @RequestMapping("/updateChanson")
    public String updateChanson(@ModelAttribute("chanson") Chanson chanson,
                                @RequestParam("date") String date,
                                ModelMap modelMap) throws ParseException {
        SimpleDateFormat dateformat = new SimpleDateFormat("yyyy-MM-dd");
        Date DateSortie = dateformat.parse(String.valueOf(date));
        chanson.setDateSortie(DateSortie);

        chansonService.updateChanson(chanson);
        List<Chanson> chansons = chansonService.getAllChansons();
        modelMap.addAttribute("chansons", chansons);
        return "listeChansons";
    }
}