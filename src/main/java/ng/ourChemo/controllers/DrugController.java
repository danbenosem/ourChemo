package ng.ourChemo.controllers;

import ng.ourChemo.data.models.Drug;
import ng.ourChemo.exception.MedicineNotFoundException;
import ng.ourChemo.services.DrugService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<Object> findDrugs(@RequestParam(required = false) String search) {
        ArrayList<Drug> drugs = drugService.findDrugs(search);
        return new ResponseEntity<Object>(drugs, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> findById(@PathVariable String id) {
        try {
            Drug drug = drugService.findById(id);
            return new ResponseEntity<Object>(drug, HttpStatus.OK);
        } catch (MedicineNotFoundException exception) {
            return new ResponseEntity<Object>(exception.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
}
