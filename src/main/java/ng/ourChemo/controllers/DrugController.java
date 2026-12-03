package ng.ourChemo.controllers;

import ng.ourChemo.data.models.Drug;
import ng.ourChemo.services.DrugService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/drugs")
public class DrugController {

    private DrugService drugService;

    public DrugController(DrugService drugService) {
        this.drugService = drugService;
    }

    @GetMapping
    public ArrayList<Drug> findDrugs(@RequestParam(required = false) String search) {
        return drugService.findDrugs(search);
    }

    @GetMapping("/{id}")
    public Drug findById(@PathVariable String id) {
        return drugService.findById(id);
    }
}
